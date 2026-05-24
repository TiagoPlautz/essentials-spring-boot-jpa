package br.com.tiago.spring_boot_essentials_data_jpa.services;

import br.com.tiago.spring_boot_essentials_data_jpa.dto.TreinoDto;
import br.com.tiago.spring_boot_essentials_data_jpa.entity.AlunosEntity;
import br.com.tiago.spring_boot_essentials_data_jpa.entity.ExerciciosEntity;
import br.com.tiago.spring_boot_essentials_data_jpa.entity.TreinosEntity;
import br.com.tiago.spring_boot_essentials_data_jpa.exception.BadRequestException;
import br.com.tiago.spring_boot_essentials_data_jpa.exception.NotFoundException;
import br.com.tiago.spring_boot_essentials_data_jpa.repository.IAlunosRepository;
import br.com.tiago.spring_boot_essentials_data_jpa.repository.IExerciosRepository;
import br.com.tiago.spring_boot_essentials_data_jpa.repository.ITreinosRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class TreinoService {

    private final IAlunosRepository alunosRepository;
    private final IExerciosRepository exerciosRepository;
    private final ITreinosRepository treinosRepository;

    public void criarTreino(TreinoDto treinoDto) throws NotFoundException {
        Set<ExerciciosEntity> exercicios = new HashSet<>();
        AlunosEntity aluno = alunosRepository.findById(treinoDto.getAlunoId())
                .orElseThrow(() -> new NotFoundException("Aluno não encontrado."));

        TreinosEntity treino = treinosRepository.findByNomeAndAlunoId(treinoDto.getNome(), treinoDto.getAlunoId())
                .orElse(null);

        if (treino != null) {
            throw new BadRequestException("Treino com o mesmo nome já existe para este aluno.");
        }

        for (Integer exercicioId : treinoDto.getExerciciosIds()) {
            ExerciciosEntity exercicio = exerciosRepository.findById(exercicioId)
                    .orElseThrow(() -> new NotFoundException(String.format("Exercicio %s não encontrado", exercicioId)));

            exercicios.add(exercicio);
        }

        treino = TreinosEntity.builder()
                .nome(treinoDto.getNome())
                .aluno(aluno)
                .exercicios(exercicios)
                .build();

        treinosRepository.save(treino);
    }
}

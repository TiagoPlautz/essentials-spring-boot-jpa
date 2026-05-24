package br.com.tiago.spring_boot_essentials_data_jpa.services;

import br.com.tiago.spring_boot_essentials_data_jpa.dto.AlunoDto;
import br.com.tiago.spring_boot_essentials_data_jpa.entity.AlunosEntity;
import br.com.tiago.spring_boot_essentials_data_jpa.entity.AvaliacoesFisicasEntity;
import br.com.tiago.spring_boot_essentials_data_jpa.entity.TreinosEntity;
import br.com.tiago.spring_boot_essentials_data_jpa.exception.BadRequestException;
import br.com.tiago.spring_boot_essentials_data_jpa.exception.NotFoundException;
import br.com.tiago.spring_boot_essentials_data_jpa.repository.IAlunosRepository;
import br.com.tiago.spring_boot_essentials_data_jpa.repository.IAvaliacoesFisicasRepository;
import br.com.tiago.spring_boot_essentials_data_jpa.repository.ITreinosRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AlunosService {

    private final IAvaliacoesFisicasRepository avaliacoesFisicasRepository;
    private final ITreinosRepository treinosRepository;
    private final IAlunosRepository alunosRepository;

    public void criarAluno(AlunoDto alunoDto) throws BadRequestException {
        AlunosEntity aluno = alunosRepository.findByEmail(alunoDto.getEmail())
                .orElse(null);

        if (aluno != null) {
            throw new BadRequestException("Já existe um aluno cadastrado com o email: " + alunoDto.getEmail());
        }

        alunosRepository.save(AlunosEntity.builder()
                .nome(alunoDto.getNome())
                .email(alunoDto.getEmail())
                .build());

    }

    public AvaliacoesFisicasEntity getAlunoAvaliacao(Integer alunoId) {
        AlunosEntity aluno = alunosRepository.findByIdFetch(alunoId)
                .orElseThrow(() -> new NotFoundException("Aluno não encontrado."));

        AvaliacoesFisicasEntity avaliacao = aluno.getAvaliacoesFisicas();

        if(avaliacao == null) {
            throw new NotFoundException("Avaliação física não encontrada para o aluno");
        }

        return avaliacao;
    }

    @Transactional(rollbackFor = Exception.class)
    public void deletarAluno(Integer alunoId) throws NotFoundException {
        AlunosEntity aluno = alunosRepository.findById(alunoId)
                .orElseThrow(() -> new NotFoundException("Aluno não encontrado."));

        List<Integer> treinosAlunoId = aluno.getTreinos().stream()
                .map(TreinosEntity::getId)
                .toList();

        treinosRepository.deleteAllById(treinosAlunoId);

        alunosRepository.deleteById(alunoId);

        avaliacoesFisicasRepository.deleteById(aluno.getAvaliacoesFisicas().getId());
    }
}

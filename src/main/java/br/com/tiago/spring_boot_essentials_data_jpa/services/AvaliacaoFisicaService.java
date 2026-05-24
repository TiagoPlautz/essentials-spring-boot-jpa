package br.com.tiago.spring_boot_essentials_data_jpa.services;

import br.com.tiago.spring_boot_essentials_data_jpa.dto.AvaliacaoFisicaDto;
import br.com.tiago.spring_boot_essentials_data_jpa.dto.AvaliacoesFisicasProjection;
import br.com.tiago.spring_boot_essentials_data_jpa.entity.AlunosEntity;
import br.com.tiago.spring_boot_essentials_data_jpa.entity.AvaliacoesFisicasEntity;
import br.com.tiago.spring_boot_essentials_data_jpa.exception.BadRequestException;
import br.com.tiago.spring_boot_essentials_data_jpa.exception.NotFoundException;
import br.com.tiago.spring_boot_essentials_data_jpa.repository.IAlunosRepository;
import br.com.tiago.spring_boot_essentials_data_jpa.repository.IAvaliacoesFisicasRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AvaliacaoFisicaService {

    private final IAlunosRepository alunosRepository;
    private final IAvaliacoesFisicasRepository avaliacoesFisicasRepository;

    public void criarAvaliacaoFisica(AvaliacaoFisicaDto avaliacaoFisicaDto) throws NotFoundException, BadRequestException {

        AlunosEntity aluno = alunosRepository.findById(avaliacaoFisicaDto.getAlunoId()).
                orElseThrow(() -> new NotFoundException("Aluno não encontrado"));

        AvaliacoesFisicasEntity avaliacaoFisica = aluno.getAvaliacoesFisicas();

        if (avaliacaoFisica != null) {
            throw new BadRequestException("Avaliação física já existe para este aluno");
        }

        avaliacaoFisica = AvaliacoesFisicasEntity.builder()
                .peso(avaliacaoFisicaDto.getPeso())
                .altura(avaliacaoFisicaDto.getAltura())
                .porcentagemGorduraCorporal(avaliacaoFisicaDto.getPorcentagemGorduraCorporal())
                .build();

        aluno.setAvaliacoesFisicas(avaliacaoFisica);
        alunosRepository.save(aluno);
    }

    public List<AvaliacoesFisicasProjection> getAllAvaliacoes() {
        return avaliacoesFisicasRepository.getAllAvaliacoes();
    }

    public Page<AvaliacoesFisicasProjection> getAllAvaliacoesPageable(Integer page, Integer size) {
        return avaliacoesFisicasRepository.getAllAvaliacoesPageable(PageRequest.of(page, size));
    }
}

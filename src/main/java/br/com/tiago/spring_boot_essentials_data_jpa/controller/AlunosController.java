package br.com.tiago.spring_boot_essentials_data_jpa.controller;

import br.com.tiago.spring_boot_essentials_data_jpa.dto.AlunoDto;
import br.com.tiago.spring_boot_essentials_data_jpa.dto.ExercicioDto;
import br.com.tiago.spring_boot_essentials_data_jpa.entity.AvaliacoesFisicasEntity;
import br.com.tiago.spring_boot_essentials_data_jpa.entity.ExerciciosEntity;
import br.com.tiago.spring_boot_essentials_data_jpa.exception.BadRequestException;
import br.com.tiago.spring_boot_essentials_data_jpa.exception.NotFoundException;
import br.com.tiago.spring_boot_essentials_data_jpa.services.AlunosService;
import br.com.tiago.spring_boot_essentials_data_jpa.services.ExerciciosService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/alunos")
@RequiredArgsConstructor
@Validated
public class AlunosController {

    private final AlunosService alunosService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void criarAluno(@Valid @RequestBody AlunoDto alunoDto) throws BadRequestException {
        alunosService.criarAluno(alunoDto);
    }

    @PreAuthorize("#alunoId == authentication.principal.id or hasRole('ADMIN')")
    @GetMapping("/{alunoId}/avaliacao")
    public AvaliacoesFisicasEntity getAvaliacaoFisica(@PathVariable Integer alunoId) {
        return alunosService.getAlunoAvaliacao(alunoId);
    }

    @DeleteMapping("/{alunoId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void removerAluno(@PathVariable Integer alunoId) throws NotFoundException {
        alunosService.deletarAluno(alunoId);
    }
}

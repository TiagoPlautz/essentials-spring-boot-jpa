package br.com.tiago.spring_boot_essentials_data_jpa.repository;

import br.com.tiago.spring_boot_essentials_data_jpa.dto.AvaliacoesFisicasProjection;
import br.com.tiago.spring_boot_essentials_data_jpa.entity.AvaliacoesFisicasEntity;
import br.com.tiago.spring_boot_essentials_data_jpa.entity.TreinosEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.NativeQuery;

import java.util.List;

public interface IAvaliacoesFisicasRepository extends JpaRepository<AvaliacoesFisicasEntity, Integer> {

    @NativeQuery(value = """
            SELECT
                a.id AS idAluno,
                a.nome AS nomeAluno,
                af.id AS idAvaliacao,
                af.peso AS peso,
                af.altura AS altura,
                af.porcentagem_gordura_corporal AS percentualGorduraCorporal
            FROM avaliacoes_fisicas af
            JOIN alunos a ON a.avaliacao_fisica_id = af.id
            """)
    List<AvaliacoesFisicasProjection> getAllAvaliacoes();

    @NativeQuery(value = """
            SELECT
                a.id AS idAluno,
                a.nome AS nomeAluno,
                af.id AS idAvaliacao,
                af.peso AS peso,
                af.altura AS altura,
                af.porcentagem_gordura_corporal AS percentualGorduraCorporal
            FROM avaliacoes_fisicas af
            JOIN alunos a ON a.avaliacao_fisica_id = af.id
            """,
            countQuery = """
                    SELECT COUNT(af.*)
                    FROM avaliacoes_fisicas af
                    JOIN alunos a 
                    ON a.avaliacao_fisica_id = af.id
                    """)
    Page<AvaliacoesFisicasProjection> getAllAvaliacoesPageable(Pageable pageable);

}

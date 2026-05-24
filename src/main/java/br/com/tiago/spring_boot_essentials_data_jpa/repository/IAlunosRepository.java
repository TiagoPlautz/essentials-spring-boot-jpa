package br.com.tiago.spring_boot_essentials_data_jpa.repository;

import br.com.tiago.spring_boot_essentials_data_jpa.entity.AlunosEntity;
import br.com.tiago.spring_boot_essentials_data_jpa.entity.TreinosEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import javax.swing.text.html.Option;
import java.util.Optional;

public interface IAlunosRepository extends JpaRepository<AlunosEntity, Integer> {

    Optional<AlunosEntity> findByEmail(String email);

    @Query(value = "SELECT a FROM AlunosEntity a JOIN FETCH a.avaliacoesFisicas where a.id = :alunoId")
    Optional<AlunosEntity> findByIdFetch(Integer alunoId);
}

package br.com.tiago.spring_boot_essentials_data_jpa.repository;

import br.com.tiago.spring_boot_essentials_data_jpa.entity.ExerciciosEntity;
import br.com.tiago.spring_boot_essentials_data_jpa.entity.TreinosEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ITreinosRepository extends JpaRepository<TreinosEntity, Integer> {

    Optional<TreinosEntity> findByNomeAndAlunoId(String nome, Integer alunoId);
}

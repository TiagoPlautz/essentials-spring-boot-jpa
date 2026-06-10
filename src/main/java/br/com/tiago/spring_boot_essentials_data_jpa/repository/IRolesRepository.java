package br.com.tiago.spring_boot_essentials_data_jpa.repository;

import br.com.tiago.spring_boot_essentials_data_jpa.entity.RolesEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface IRolesRepository extends JpaRepository<RolesEntity, Integer> {

    Optional<RolesEntity> findByNome(String role);
}

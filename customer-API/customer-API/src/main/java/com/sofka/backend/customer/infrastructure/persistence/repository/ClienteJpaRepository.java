package com.sofka.backend.customer.infrastructure.persistence.repository;

import com.sofka.backend.customer.infrastructure.persistence.entity.ClienteEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface  ClienteJpaRepository extends JpaRepository<ClienteEntity,Long> {

    Optional<ClienteEntity> findByPersonaEntityIdentificacion(String identificacion);




}

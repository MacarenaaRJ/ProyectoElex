package com.justiciaSpring.repository;

import com.justiciaSpring.entity.TipoDeExpediente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TipoDeExpedienteRepository extends JpaRepository<TipoDeExpediente, Long> {
    
}
package com.justiciaSpring.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.justiciaSpring.entity.Actuacion;

public interface ActuacionRepository extends JpaRepository<Actuacion, Long> {
    
}

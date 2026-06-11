package com.justiciaSpring.services;

import com.justiciaSpring.DTOs.ActuacionDto;
import com.justiciaSpring.entity.Actuacion;
import com.justiciaSpring.repository.ActuacionRepository;
import com.justiciaSpring.services.ExpedienteService.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ActuacionService {

    @Autowired
    private ActuacionRepository actuacionRepository;

    public List<ActuacionDto> findAllActuaciones() {
    return actuacionRepository.findAll().stream()
            .map(this::convertToDto)
            .collect(Collectors.toList());
    }
    private ActuacionDto convertToDto(Actuacion actuacion) {
        ActuacionDto dto = new ActuacionDto();
        dto.setId(actuacion.getId());
        dto.setFechaActuacion(actuacion.getFechaActuacion());
        dto.setDescripcion(actuacion.getDescripcion());
        dto.setBorrado(actuacion.getBorrado());
        if (actuacion.getExpediente() != null) {
            dto.setNumeroExpediente(actuacion.getExpediente().getNumeroExpediente());
        }
        return dto;
    }

    public Optional<Actuacion> actuacionGetById(Long id) {
        return actuacionRepository.findById(id);
    }

    public Actuacion updateActuacion(Long id, Actuacion actuacion) {
        return actuacionRepository.findById(id).map(existingActuacion -> {
            if (actuacion.getFechaActuacion() != null) {
                existingActuacion.setFechaActuacion(actuacion.getFechaActuacion());
            }
            if (actuacion.getDescripcion() != null) {
                existingActuacion.setDescripcion(actuacion.getDescripcion());
            }
            if (actuacion.getBorrado() != null) {
                existingActuacion.setBorrado(actuacion.getBorrado());
            }
            if (actuacion.getExpediente() != null) {
                existingActuacion.setExpediente(actuacion.getExpediente());
            }
            if (actuacion.getDocumentos() != null) {
                existingActuacion.setExpediente(actuacion.getExpediente());
            }

            return actuacionRepository.save(existingActuacion);
        }).orElseThrow(() -> new EntityNotFoundException("Actuacion con ID " + id + " no encontrada."));
    }


    public Actuacion saveActuacion(Actuacion actuacion) {
        return actuacionRepository.save(actuacion);
    }

    public Actuacion updateActuacion(Actuacion actuacion) {
        return actuacionRepository.save(actuacion);
    }

    public String deleteActuacion(Long id) {
        try {
            
            actuacionRepository.deleteById(id);
            return "Actuacion eliminada";
        } catch (Exception e) {
            return "Actuacion no encontrada";
        }
    }
}


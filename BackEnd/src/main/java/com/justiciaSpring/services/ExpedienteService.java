package com.justiciaSpring.services;
import com.justiciaSpring.DTOs.ExpedienteDto;
import com.justiciaSpring.entity.Expediente;
import com.justiciaSpring.repository.ExpedienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ExpedienteService {

    private final ExpedienteRepository expedienteRepository;

    @Autowired
    public ExpedienteService(ExpedienteRepository expedienteRepository) {
        this.expedienteRepository = expedienteRepository;
    }

    public List<ExpedienteDto> findAllExpedientes() {
    return expedienteRepository.findAll().stream()
            .map(this::convertToDto)
            .collect(Collectors.toList());
}

    private ExpedienteDto convertToDto(Expediente expediente) {
        ExpedienteDto dto = new ExpedienteDto();
        dto.setNumeroExpediente(expediente.getNumeroExpediente());
        dto.setId(expediente.getId());
        dto.setFechaInicio(expediente.getFechaInicio());
        dto.setFechaFinalizacion(expediente.getFechaFinalizacion());
        dto.setEstado(expediente.getEstado());
        dto.setBorrado(expediente.getBorrado());
        if (expediente.getTipoDeExpediente() != null) {
            dto.setNombreExpediente(expediente.getTipoDeExpediente().getNombreTipo());
            dto.setTipoDeExpediente(expediente.getTipoDeExpediente().getId());
        }
        return dto;
    }

    public Optional<Expediente> findExpedienteById(Long id) {
        return expedienteRepository.findById(id);
    }

    @Transactional
    public Expediente saveExpediente(Expediente expediente) {
        return expedienteRepository.save(expediente);
    }

    @Transactional
    public Expediente updateExpediente(Expediente updatedExpediente) {
        return expedienteRepository.save(updatedExpediente);
    }

    @Transactional
    public void deleteExpediente(Long id) {
        if (!expedienteRepository.existsById(id)) {
            throw new EntityNotFoundException("Expediente not found with id: " + id);
        }
        expedienteRepository.deleteById(id);
    }

    public static class EntityNotFoundException extends RuntimeException {
        public EntityNotFoundException(String message) {
            super(message);
        }
    }
}


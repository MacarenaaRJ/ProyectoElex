package com.justiciaSpring.services;
import com.justiciaSpring.entity.TipoDeExpediente;
import com.justiciaSpring.repository.TipoDeExpedienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
public class TipoDeExpedienteService {

    private final TipoDeExpedienteRepository tipoDeExpedienteRepository;

    @Autowired
    public TipoDeExpedienteService(TipoDeExpedienteRepository tipoDeExpedienteRepository) {
        this.tipoDeExpedienteRepository = tipoDeExpedienteRepository;
    }

    public List<TipoDeExpediente> findAllTiposDeExpediente() {
        return tipoDeExpedienteRepository.findAll();
    }

    public Optional<TipoDeExpediente> findTipoDeExpedienteById(Long id) {

        
        return tipoDeExpedienteRepository.findById(id);
    }

    @Transactional
    public TipoDeExpediente saveTipoDeExpediente(TipoDeExpediente tipoDeExpediente) {
        return tipoDeExpedienteRepository.save(tipoDeExpediente);
    }

    @Transactional
    public TipoDeExpediente updateTipoDeExpediente(TipoDeExpediente updatedTipoDeExpediente) {
        return tipoDeExpedienteRepository.save(updatedTipoDeExpediente);
    }

    @Transactional
    public void deleteTipoDeExpediente(Long id) {
        if (!tipoDeExpedienteRepository.existsById(id)) {
            throw new EntityNotFoundException("Tipo de Expediente no se encuentra con el id: " + id);
        }
        tipoDeExpedienteRepository.deleteById(id);
    }

    public static class EntityNotFoundException extends RuntimeException {
        public EntityNotFoundException(String message) {
            super(message);
        }
    }
}


package com.justiciaSpring.controller;
import com.justiciaSpring.DTOs.ExpedienteDto;
import com.justiciaSpring.entity.Expediente;
import com.justiciaSpring.entity.TipoDeExpediente;
import com.justiciaSpring.services.ExpedienteService;
import com.justiciaSpring.services.TipoDeExpedienteService;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/expedientes")
public class ExpedienteController {

    private ExpedienteService expedienteService;
    private TipoDeExpedienteService tipoDeExpedienteService;

    @Autowired
    public ExpedienteController(ExpedienteService expedienteService, TipoDeExpedienteService tipoDeExpedienteService) {
        this.expedienteService = expedienteService;
        this.tipoDeExpedienteService = tipoDeExpedienteService;
    }

    // Manejo de errores
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> handleIllegalArgumentException(IllegalArgumentException ex) {
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.BAD_REQUEST);
    }

    @GetMapping
    public List<ExpedienteDto> getAllExpedientes() {
        return expedienteService.findAllExpedientes();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getExpedienteById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(expedienteService.findExpedienteById(id)
                    .orElseThrow(() -> new EntityNotFoundException("Expediente no encontrado con el id: " + id)));
        } catch (EntityNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Error: " + e.getMessage());
        }
    }

    @PostMapping
    public Expediente createExpediente(@RequestBody ExpedienteDto expedienteDTO) {
        if (expedienteDTO.getTipoDeExpediente() == null) {
            throw new IllegalArgumentException("El tipo de expediente es obligatorio");
        }
        TipoDeExpediente tipo = tipoDeExpedienteService.findTipoDeExpedienteById(expedienteDTO.getTipoDeExpediente())
                                    .orElseThrow(() -> new EntityNotFoundException("Tipo de Expediente not found with id: " + expedienteDTO.getTipoDeExpediente()));
        Expediente expediente = new Expediente();
        expediente.setNumeroExpediente(expedienteDTO.getNumeroExpediente());
        expediente.setFechaInicio(expedienteDTO.getFechaInicio());
        expediente.setTipoExpedienteId(tipo); // Establecer el tipo de expediente
        expediente.setEstado(expedienteDTO.getEstado());
        expediente.setBorrado(expedienteDTO.getBorrado());
        expediente.setFechaFinalizacion(expedienteDTO.getFechaFinalizacion());
        return expedienteService.saveExpediente(expediente);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<?> updateExpediente(@PathVariable Long id, @RequestBody ExpedienteDto expedienteDTO) {
        try {
            Expediente expediente = expedienteService.findExpedienteById(id)
                                    .orElseThrow(() -> new EntityNotFoundException("Expediente no encontrado con el id: " + id));
    
            if (expedienteDTO.getNumeroExpediente() != null) {
                expediente.setNumeroExpediente(expedienteDTO.getNumeroExpediente());
            }
            if (expedienteDTO.getFechaInicio() != null) {
                expediente.setFechaInicio(expedienteDTO.getFechaInicio());
            }
            if (expedienteDTO.getEstado() != null) {
                expediente.setEstado(expedienteDTO.getEstado());
            }
            if (expedienteDTO.getBorrado() != null) {
                expediente.setBorrado(expedienteDTO.getBorrado());
            }
            if (expedienteDTO.getFechaFinalizacion() != null) {
                expediente.setFechaFinalizacion(expedienteDTO.getFechaFinalizacion());
            }
            if (expedienteDTO.getTipoDeExpediente() != null) {
                TipoDeExpediente tipo = tipoDeExpedienteService.findTipoDeExpedienteById(expedienteDTO.getTipoDeExpediente())
                    .orElseThrow(() -> new EntityNotFoundException("Tipo de Expediente no encontrado con el id: " + expedienteDTO.getTipoDeExpediente()));
                expediente.setTipoExpedienteId(tipo);
            }
    
            return ResponseEntity.ok(expedienteService.updateExpediente(expediente));
    
        } catch (EntityNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("No se puedo actualizar el expediente con el id: " + id + ". Error: " + e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteExpediente(@PathVariable Long id) {
        try {
            expedienteService.deleteExpediente(id);
            return ResponseEntity.status(HttpStatus.OK).body("Expediente eliminado con exito");
        } catch (EntityNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("El expediente no se encontro y no se puedo eliminar con el id: " + id);
        }
    }
}

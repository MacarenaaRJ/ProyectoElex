package com.justiciaSpring.controller;
import com.justiciaSpring.entity.TipoDeExpediente;
import com.justiciaSpring.services.TipoDeExpedienteService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/tiposDeExpediente")
public class TipoDeExpedienteController {

    private final TipoDeExpedienteService tipoDeExpedienteService;

    @Autowired
    public TipoDeExpedienteController(TipoDeExpedienteService tipoDeExpedienteService) {
        this.tipoDeExpedienteService = tipoDeExpedienteService;
    }

    @GetMapping
    public List<TipoDeExpediente> getAllTiposDeExpediente() {
        return tipoDeExpedienteService.findAllTiposDeExpediente();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getTipoDeExpedienteById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(tipoDeExpedienteService.findTipoDeExpedienteById(id)
                    .orElseThrow(() -> new EntityNotFoundException("Tipo de Expediente no encontrado con id: " + id)));
        } catch (EntityNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Error en la busqueda del id: " + e.getMessage());
        }
    }

    @PostMapping
    public ResponseEntity<?> createTipoDeExpediente(@RequestBody TipoDeExpediente tipoExpediente) {
        try {
            
            TipoDeExpediente exp = tipoDeExpedienteService.saveTipoDeExpediente(tipoExpediente);
            return ResponseEntity.status(HttpStatus.CREATED).body(exp);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Error al crear el tipo de expediente: " + e);
        }
    }

    @PatchMapping("/{id}")
    public ResponseEntity<?> updateTipoDeExpediente(@PathVariable Long id, @RequestBody TipoDeExpediente tipoDeExpediente) {
        try {
            TipoDeExpediente expediente = tipoDeExpedienteService.findTipoDeExpedienteById(id)
                                        .orElseThrow(() -> new EntityNotFoundException("Expediente no encontrado con el id: " + id));
    
            if (tipoDeExpediente.getBorrado() != null) {
                expediente.setBorrado(tipoDeExpediente.getBorrado());
            }
            if (tipoDeExpediente.getDescripcion() != null) {
                expediente.setDescripcion(tipoDeExpediente.getDescripcion());
            }
            if (tipoDeExpediente.getNombreTipo() != null) {
                expediente.setNombreTipo(tipoDeExpediente.getNombreTipo());
            }
            return ResponseEntity.ok(tipoDeExpedienteService.updateTipoDeExpediente(expediente));
    
        } catch (EntityNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("No se puedo actualizar el expediente con el id: " + id + ". \nError: " + e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteTipoDeExpediente(@PathVariable Long id) {
        try {
            tipoDeExpedienteService.deleteTipoDeExpediente(id);
            Map<String, String> response = new HashMap<>();
            response.put("message", "Expediente eliminado con exito");
            return ResponseEntity.status(HttpStatus.OK).body(response);
        } catch (EntityNotFoundException e) {
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("error", "El expediente no se encontro y no se pudo eliminar con el id: " + id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
        }
    }

}

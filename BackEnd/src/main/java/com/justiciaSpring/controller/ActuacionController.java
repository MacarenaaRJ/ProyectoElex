package com.justiciaSpring.controller;
import com.justiciaSpring.DTOs.ActuacionDto;
import com.justiciaSpring.entity.Actuacion;
import com.justiciaSpring.services.ActuacionService;
import com.justiciaSpring.services.ExpedienteService.EntityNotFoundException;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/actuaciones")
@Tag(name = "Elex resource")
public class ActuacionController {

    private final ActuacionService actuacionService;

    @Autowired
    public ActuacionController(ActuacionService actuacionService) {
        this.actuacionService = actuacionService;
    }

    @GetMapping
    @Operation(summary = "Get all actuaciones")
    public List<ActuacionDto> getAllActuaciones() {
        return actuacionService.findAllActuaciones();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get all actuaciones")
    public ResponseEntity<Object> getActuacionById(@PathVariable Long id) {
        try {
            Optional<Actuacion> actuacion = actuacionService.actuacionGetById(id);
            if (!actuacion.isPresent()) {
                // La actuación no se encuentra, por lo que se devuelve un error 404
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No se encuentra la actuación con el id: " + id);
            }
            // Si se encuentra la actuación, se devuelve
            return ResponseEntity.ok(actuacion.get());
        } catch (Exception e) {
            // Se captura cualquier otra excepción y se devuelve un error 500
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error al buscar la actuación: " + e.getMessage());
        }
    }
    

    @PostMapping
    @Operation(summary = "Get all actuaciones")
    public Actuacion createActuacion(@RequestBody Actuacion actuacion) {
        return actuacionService.saveActuacion(actuacion);
    }

    @PatchMapping("/{id}")
    @Operation(summary = "Get all actuaciones")
    public ResponseEntity<?> updateActuacion(@PathVariable Long id, @RequestBody Actuacion actuacion) {
        try {
            Actuacion updatedActuacion = actuacionService.updateActuacion(id, actuacion);
            return ResponseEntity.ok(updatedActuacion);
        } catch (EntityNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error al actualizar la actuación: " + e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Get all actuaciones")
    public ResponseEntity<Object> deleteActuacion(@PathVariable Long id) {
        String respuesta = actuacionService.deleteActuacion(id);
        return ResponseEntity.ok(respuesta + ": " + id);
    }
}


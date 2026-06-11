package com.justiciaSpring.controller;
import com.justiciaSpring.DTOs.DocumentoDTO;
import com.justiciaSpring.entity.Actuacion;
import com.justiciaSpring.entity.Documento;
import com.justiciaSpring.services.ActuacionService;
import com.justiciaSpring.services.DocumentoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/documentos")
public class DocumentoController {

    private final DocumentoService documentoService;
    private final ActuacionService actuacionService;

    @Autowired
    public DocumentoController(DocumentoService documentoService, ActuacionService actuacionService) {
        this.documentoService = documentoService;
        this.actuacionService = actuacionService;
    }

    @GetMapping
    public ResponseEntity<List<DocumentoDTO>> getAllDocumentos() {
        return ResponseEntity.ok(documentoService.findAllDocumentos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Documento> getDocumentoById(@PathVariable Long id) {
        return documentoService.findDocumentoById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Documento> createDocumento(
            @RequestParam("nombre") String nombre,
            @RequestParam("fechaCreacion") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaCreacion,
            @RequestParam("contenidoBlob") MultipartFile contenidoBlob,
            @RequestParam("actuacionId") Long actuacionId,
            @RequestParam("borrado") Boolean borrado) {

        Documento documento = new Documento();
        documento.setNombre(nombre);
        LocalDate fechaCreacionLocalDate = fechaCreacion;
        Date fechaCreacionDate = Date.from(fechaCreacionLocalDate.atStartOfDay(ZoneId.systemDefault()).toInstant());
        documento.setFechaCreacion(fechaCreacionDate);
        documento.setBorrado(borrado);

        try {
            Actuacion actuacion = actuacionService.actuacionGetById(actuacionId)
                .orElseThrow(() -> new RuntimeException("Actuacion not found with id: " + actuacionId));
            documento.setActuacion(actuacion);
            System.out.println("Esto es el id que llega: " + actuacionId);

            // Convirtiendo MultipartFile a byte[]
            byte[] blob = contenidoBlob.getBytes();
            documento.setContenidoBlob(blob);
        } catch (IOException e) {
            return ResponseEntity.internalServerError().body(null);
        }

        Documento savedDocumento = documentoService.saveDocumento(documento);
        return ResponseEntity.ok(savedDocumento);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<Documento> updateDocumento(
            @PathVariable Long id,
            @RequestParam("nombre") String nombre,
            @RequestParam("fechaCreacion") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaCreacion,
            @RequestParam("contenidoBlob") MultipartFile contenidoBlob,
            @RequestParam("actuacionId") Long actuacionId,
            @RequestParam("borrado") Boolean borrado) {

        try {
            Documento documentoExistente = documentoService.findDocumentoById(id)
                    .orElseThrow(() -> new RuntimeException("Documento not found with id: " + id));

            documentoExistente.setNombre(nombre);
            LocalDate fechaCreacionLocalDate = fechaCreacion;
            Date fechaCreacionDate = Date.from(fechaCreacionLocalDate.atStartOfDay(ZoneId.systemDefault()).toInstant());
            documentoExistente.setFechaCreacion(fechaCreacionDate);
            documentoExistente.setBorrado(borrado);

            Actuacion actuacion = actuacionService.actuacionGetById(actuacionId)
                    .orElseThrow(() -> new RuntimeException("Actuacion not found with id: " + actuacionId));
            documentoExistente.setActuacion(actuacion);

            if (!contenidoBlob.isEmpty()) {
                byte[] blob = contenidoBlob.getBytes();
                documentoExistente.setContenidoBlob(blob);
            }

            Documento updatedDocumento = documentoService.saveDocumento(documentoExistente);
            return ResponseEntity.ok(updatedDocumento);
        } catch (IOException e) {
            return ResponseEntity.internalServerError().body(null);
        }
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteDocumento(@PathVariable Long id) {
        String respuesta = documentoService.deleteDocumento(id);
        return ResponseEntity.ok(respuesta + ": " + id);
    }
}

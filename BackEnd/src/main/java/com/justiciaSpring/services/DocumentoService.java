package com.justiciaSpring.services;
import com.justiciaSpring.DTOs.DocumentoDTO;
import com.justiciaSpring.entity.Documento;
import com.justiciaSpring.repository.DocumentoRepository;
import com.justiciaSpring.services.ExpedienteService.EntityNotFoundException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class DocumentoService {

    @Autowired
    private DocumentoRepository documentoRepository;

    public List<DocumentoDTO> findAllDocumentos() {
    return documentoRepository.findAll().stream()
            .map(this::convertToDto)
            .collect(Collectors.toList());
    }

    private DocumentoDTO convertToDto(Documento documento) {
        DocumentoDTO dto = new DocumentoDTO();
        dto.setId(documento.getId());
        dto.setNombre(documento.getNombre());
        dto.setFechaCreacion(documento.getFechaCreacion());
        dto.setContenidoBlob(documento.getContenidoBlob());
        dto.setDescripcionActuacion(documento.getActuacion().getDescripcion());
        return dto;
    }

    public Optional<Documento> findDocumentoById(Long id) {
        return documentoRepository.findById(id);
    }

    public Documento saveDocumento(Documento documento) {
        return documentoRepository.save(documento);
    }

    public Documento updateDocumento(Documento documento, Long id) {
        return documentoRepository.findById(id).map(existingDocumento -> {
            if (documento.getActuacion() != null) {
                existingDocumento.setActuacion(documento.getActuacion());
            }
            if (documento.getBorrado() != null) {
                existingDocumento.setBorrado(documento.getBorrado());
            }
            if (documento.getFechaCreacion() != null) {
                existingDocumento.setFechaCreacion(documento.getFechaCreacion());
            }
            if (documento.getContenidoBlob() != null) {
                existingDocumento.setContenidoBlob(documento.getContenidoBlob());
            }
            if (documento.getNombre() != null) {
                existingDocumento.setNombre(documento.getNombre());
            }

            return documentoRepository.save(existingDocumento);
        }).orElseThrow(() -> new EntityNotFoundException("Actuacion con ID " + id + " no encontrada."));
    }

    public String deleteDocumento(Long id) {
        try {
            
            documentoRepository.deleteById(id);
            return "Documento eliminado";
        } catch (Exception e) {
            return "Actuacion no encontrada";
        }
    }
}

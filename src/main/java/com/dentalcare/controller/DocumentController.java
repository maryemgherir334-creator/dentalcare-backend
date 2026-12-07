package com.dentalcare.controller;

import com.dentalcare.model.Document;
import com.dentalcare.repository.DocumentRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@RestController
@RequestMapping("/api/documents")
public class DocumentController {

    private final DocumentRepository documentRepository;

    public DocumentController(DocumentRepository documentRepository) {
        this.documentRepository = documentRepository;
    }

    @GetMapping
    public List<Document> getAllDocuments(@RequestParam(required = false) String patientUsername) {
        if (patientUsername != null && !patientUsername.isBlank()) {
            return documentRepository.findByPatientUsernameOrderByDateUploadDesc(patientUsername);
        }
        return documentRepository.findAllByOrderByDateUploadDesc();
    }

    @GetMapping("/{id}")
    public Document getDocumentById(@PathVariable Long id) {
        return documentRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Document introuvable (id=" + id + ")"));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Document createDocument(@Valid @RequestBody Document doc) {
        if (doc.getDateUpload() == null || doc.getDateUpload().isBlank()) {
            doc.setDateUpload(LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")));
        }
        if (doc.getChemin() == null || doc.getChemin().isBlank()) {
            doc.setChemin("uploads/" + doc.getNomFichier());
        }
        return documentRepository.save(doc);
    }

    @PutMapping("/{id}")
    public Document updateDocument(@PathVariable Long id, @Valid @RequestBody Document updated) {
        Document existing = documentRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Document introuvable (id=" + id + ")"));

        existing.setPatientUsername(updated.getPatientUsername());
        existing.setNomFichier(updated.getNomFichier());
        existing.setTypeDoc(updated.getTypeDoc());
        if (updated.getChemin() != null) {
            existing.setChemin(updated.getChemin());
        }
        return documentRepository.save(existing);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteDocument(@PathVariable Long id) {
        if (!documentRepository.existsById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Document introuvable (id=" + id + ")");
        }
        documentRepository.deleteById(id);
    }
}

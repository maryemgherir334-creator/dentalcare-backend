package com.dentalcare.controller;

import com.dentalcare.model.RendezVous;
import com.dentalcare.repository.RendezVousRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/rdv")
public class RendezVousController {

    private final RendezVousRepository rdvRepository;

    public RendezVousController(RendezVousRepository rdvRepository) {
        this.rdvRepository = rdvRepository;
    }

    @GetMapping
    public List<RendezVous> getAllRdv(@RequestParam(required = false) String patientUsername) {
        if (patientUsername != null && !patientUsername.isBlank()) {
            return rdvRepository.findByPatientUsernameOrderByDateAsc(patientUsername);
        }
        return rdvRepository.findAllByOrderByDateAsc();
    }

    @GetMapping("/{id}")
    public RendezVous getRdvById(@PathVariable Long id) {
        return rdvRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Rendez-vous introuvable (id=" + id + ")"));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public RendezVous createRdv(@Valid @RequestBody RendezVous rdv) {
        if (rdv.getStatut() == null || rdv.getStatut().isBlank()) {
            rdv.setStatut("En attente");
        }
        return rdvRepository.save(rdv);
    }

    @PutMapping("/{id}")
    public RendezVous updateRdv(@PathVariable Long id, @Valid @RequestBody RendezVous updated) {
        RendezVous existing = rdvRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Rendez-vous introuvable (id=" + id + ")"));

        existing.setPatientUsername(updated.getPatientUsername());
        existing.setMedecin(updated.getMedecin());
        existing.setDate(updated.getDate());
        existing.setHeure(updated.getHeure());
        existing.setMotif(updated.getMotif());
        if (updated.getStatut() != null && !updated.getStatut().isBlank()) {
            existing.setStatut(updated.getStatut());
        }
        return rdvRepository.save(existing);
    }

    @PatchMapping("/{id}/statut")
    public RendezVous updateStatut(@PathVariable Long id, @RequestBody Map<String, String> body) {
        RendezVous existing = rdvRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Rendez-vous introuvable (id=" + id + ")"));

        String statut = body.get("statut");
        if (statut == null || statut.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Le statut est obligatoire");
        }
        existing.setStatut(statut);
        return rdvRepository.save(existing);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteRdv(@PathVariable Long id) {
        if (!rdvRepository.existsById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Rendez-vous introuvable (id=" + id + ")");
        }
        rdvRepository.deleteById(id);
    }
}

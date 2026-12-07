package com.dentalcare.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "table_rdv")
public class RendezVous {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Le nom d'utilisateur du patient est obligatoire")
    private String patientUsername;

    @NotBlank(message = "Le médecin est obligatoire")
    private String medecin;

    @NotBlank(message = "La date est obligatoire")
    private String date;

    @NotBlank(message = "L'heure est obligatoire")
    private String heure;

    @NotBlank(message = "Le motif est obligatoire")
    private String motif;

    private String statut = "En attente"; // "En attente", "Confirmé", "Annulé"

    public RendezVous() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getPatientUsername() { return patientUsername; }
    public void setPatientUsername(String patientUsername) { this.patientUsername = patientUsername; }

    public String getMedecin() { return medecin; }
    public void setMedecin(String medecin) { this.medecin = medecin; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getHeure() { return heure; }
    public void setHeure(String heure) { this.heure = heure; }

    public String getMotif() { return motif; }
    public void setMotif(String motif) { this.motif = motif; }

    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }
}

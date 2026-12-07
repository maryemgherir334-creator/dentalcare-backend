package com.dentalcare.config;

import com.dentalcare.model.Document;
import com.dentalcare.model.RendezVous;
import com.dentalcare.model.User;
import com.dentalcare.repository.DocumentRepository;
import com.dentalcare.repository.RendezVousRepository;
import com.dentalcare.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final RendezVousRepository rdvRepository;
    private final DocumentRepository documentRepository;

    public DataInitializer(UserRepository userRepository,
                           RendezVousRepository rdvRepository,
                           DocumentRepository documentRepository) {
        this.userRepository = userRepository;
        this.rdvRepository = rdvRepository;
        this.documentRepository = documentRepository;
    }

    @Override
    public void run(String... args) {
        if (userRepository.count() == 0) {
            userRepository.save(new User("admin", "Dr", "Admin", "ADM001", "admin123", "Admin", null));
            userRepository.save(new User("youssef", "Youssef", "Ghrir", "11112000", "patient123", "Patient", "2000-03-28"));
            userRepository.save(new User("maryem", "Maryem", "Ghrir", "11111994", "patient123", "Patient", "1994-08-03"));
            userRepository.save(new User("mekki", "Mekki", "Ghrir", "11111954", "patient123", "Patient", "1954-05-16"));
            userRepository.save(new User("cherifa", "Cherifa", "Fathallah", "11111965", "patient123", "Patient", "1965-01-26"));
            userRepository.save(new User("koussay", "Koussay", "Ben Mtir", "11112020", "patient123", "Patient", "2020-07-28"));
        }

        if (rdvRepository.count() == 0) {
            RendezVous r1 = new RendezVous();
            r1.setPatientUsername("youssef");
            r1.setMedecin("Dr. Ben Ali - Dentiste");
            r1.setDate("2026-12-10");
            r1.setHeure("09:00");
            r1.setMotif("Détartrage et contrôle annuel");
            r1.setStatut("En attente");
            rdvRepository.save(r1);

            RendezVous r2 = new RendezVous();
            r2.setPatientUsername("maryem");
            r2.setMedecin("Dr. Mansour - Orthodontiste");
            r2.setDate("2026-12-12");
            r2.setHeure("14:30");
            r2.setMotif("Suivi appareil dentaire");
            r2.setStatut("Confirmé");
            rdvRepository.save(r2);
        }

        if (documentRepository.count() == 0) {
            Document d1 = new Document();
            d1.setPatientUsername("maryem");
            d1.setNomFichier("radio_panoramique.pdf");
            d1.setTypeDoc("Radio / Radiographie");
            d1.setChemin("uploads/radio_panoramique.pdf");
            d1.setDateUpload("06/12/2026 10:30");
            documentRepository.save(d1);
        }
    }
}

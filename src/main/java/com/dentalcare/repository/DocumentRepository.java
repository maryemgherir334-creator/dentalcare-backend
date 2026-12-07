package com.dentalcare.repository;

import com.dentalcare.model.Document;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DocumentRepository extends JpaRepository<Document, Long> {
    List<Document> findByPatientUsernameOrderByDateUploadDesc(String patientUsername);
    List<Document> findAllByOrderByDateUploadDesc();
}

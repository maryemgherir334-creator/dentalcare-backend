package com.dentalcare;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class ApiTests {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void seedDataAndCrudEndpointsWork() throws Exception {
        // Seeded admin login
        mockMvc.perform(post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"username\":\"admin\",\"pwd\":\"admin123\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.role").value("Admin"));

        // 5 seeded patients (Cherifa, Koussay, Maryem, Mekki, Youssef)
        mockMvc.perform(get("/api/users").param("role", "Patient"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(5)))
                .andExpect(jsonPath("$[0].dateNaissance").exists());

        // RDV list + 404 check
        mockMvc.perform(get("/api/rdv"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].medecin").exists());

        mockMvc.perform(get("/api/rdv/99999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").exists());

        // Documents list
        mockMvc.perform(get("/api/documents"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].nomFichier").exists());
    }
}

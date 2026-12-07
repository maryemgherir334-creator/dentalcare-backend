package com.dentalcare.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "table_user")
public class User {

    @Id
    @NotBlank(message = "Le CIN est obligatoire")
    private String cin;

    @NotBlank(message = "Le prénom est obligatoire")
    private String fname;

    @NotBlank(message = "Le nom est obligatoire")
    private String lname;

    @NotBlank(message = "Le nom d'utilisateur est obligatoire")
    @Column(unique = true, nullable = false)
    private String username;

    @NotBlank(message = "Le mot de passe est obligatoire")
    @Column(nullable = false)
    private String pwd;

    @NotBlank(message = "Le rôle est obligatoire")
    @Column(nullable = false)
    private String role; // "Patient" ou "Admin"

    private String dateNaissance;

    public User() {}

    public User(String username, String fname, String lname, String cin, String pwd, String role, String dateNaissance) {
        this.username = username;
        this.fname = fname;
        this.lname = lname;
        this.cin = cin;
        this.pwd = pwd;
        this.role = role;
        this.dateNaissance = dateNaissance;
    }

    public String getCin() { return cin; }
    public void setCin(String cin) { this.cin = cin; }

    public String getFname() { return fname; }
    public void setFname(String fname) { this.fname = fname; }

    public String getLname() { return lname; }
    public void setLname(String lname) { this.lname = lname; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPwd() { return pwd; }
    public void setPwd(String pwd) { this.pwd = pwd; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public String getDateNaissance() { return dateNaissance; }
    public void setDateNaissance(String dateNaissance) { this.dateNaissance = dateNaissance; }
}

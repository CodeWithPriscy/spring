package com.example.login.model;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "engineers_login")
public class EngineerLoginModel {

    @Id
    @Column(name = "eng_id", nullable = false, updatable = false)
    private String engId;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    private String password;

    private boolean passwordChanged = false;

    public EngineerLoginModel() {
        // Generate a UUID automatically for the ID
        this.engId = UUID.randomUUID().toString();
    }

    public EngineerLoginModel(String email, String password) {
        this.engId = UUID.randomUUID().toString();
        this.email = email;
        this.password = password;
    }

    // Getters & Setters
    public String getEngId() {
        return engId;
    }

    public void setEngId(String engId) {
        this.engId = engId;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public boolean isPasswordChanged() {
        return passwordChanged;
    }

    public void setPasswordChanged(boolean passwordChanged) {
        this.passwordChanged = passwordChanged;
    }
}

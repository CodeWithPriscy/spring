package com.example.login.repository;

import com.example.login.model.EngineerLoginModel;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface EngineerLoginRepository extends JpaRepository<EngineerLoginModel, String> {
    EngineerLoginModel findByEmail(String email);
}

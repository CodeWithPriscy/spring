package com.example.login.util;


import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.example.login.model.EngineerLoginModel;
import com.example.login.repository.EngineerLoginRepository;

@Component
public class DataLoader implements CommandLineRunner {

    private final EngineerLoginRepository engineerRepository;
    private final PasswordEncoder passwordEncoder;

    public DataLoader(EngineerLoginRepository engineerRepository, PasswordEncoder passwordEncoder) {
        this.engineerRepository = engineerRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {
        // This method runs automatically when the application starts.
        // It creates initial user records with a default, encoded password.

        if (engineerRepository.count() == 0) {
            // Create a default user with an encoded password
         

            // Save the user to the database with the encoded password
            engineerRepository.save(new EngineerLoginModel("arun.kumar@example.com", passwordEncoder.encode("welcome@123")));
            engineerRepository.save(new EngineerLoginModel("priya.reddy@example.com", passwordEncoder.encode("welcome@123")));
            engineerRepository.save(new EngineerLoginModel("karthik.sharma@example.com", passwordEncoder.encode("welcome@123")));
            engineerRepository.save(new EngineerLoginModel("meena.iyer@example.com", passwordEncoder.encode("welcome@123")));
            engineerRepository.save(new EngineerLoginModel("suresh.babu@example.com", passwordEncoder.encode("welcome@123")));
            engineerRepository.save(new EngineerLoginModel("anjali.menon@example.com", passwordEncoder.encode("welcome@123")));
            engineerRepository.save(new EngineerLoginModel("ravi.teja@example.com", passwordEncoder.encode("welcome@123")));
            engineerRepository.save(new EngineerLoginModel("divya.nair@example.com", passwordEncoder.encode("welcome@123")));
            engineerRepository.save(new EngineerLoginModel("vikram.singh@example.com", passwordEncoder.encode("welcome@123")));
            engineerRepository.save(new EngineerLoginModel("lakshmi.prasad@example.com", passwordEncoder.encode("welcome@123")));
            
            System.out.println("Default users have been created with the encoded password.");
        }
    }
}


    
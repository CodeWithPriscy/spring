package com.example.login.service;

import com.example.login.model.EngineerLoginModel;
import com.example.login.repository.EngineerLoginRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import java.util.Collections;

@Service
public class EngineerLoginService implements UserDetailsService {

    private final EngineerLoginRepository engineerRepository;

    @Autowired
    public EngineerLoginService(EngineerLoginRepository engineerRepository) {
        this.engineerRepository = engineerRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        // The method name is "loadUserByUsername" but we are using the email as the username.
        EngineerLoginModel engineer = engineerRepository.findByEmail(email);
        if (engineer == null) {
            throw new UsernameNotFoundException("Email not found: " + email);
        }

        // Return a Spring Security User object with the email as the username.
        // We do NOT re-encode the password here. Spring Security will compare it with the user-provided password.
        return new User(
                engineer.getEmail(),
                engineer.getPassword(),
                Collections.emptyList()
        );
    }
}

package com.newsletter.service;

import com.newsletter.entity.User;
import com.newsletter.repository.UserRepository;
import com.newsletter.util.JwtUtil;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final MongoTemplate mongoTemplate;

    public AuthService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            JwtUtil jwtUtil,
            MongoTemplate mongoTemplate
    ) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
        this.mongoTemplate = mongoTemplate;
    }

    // Register
    public String register(User user) {
        // check if user already exist
        if (userRepository.findByUsername(user.getUsername()).isPresent()) {
            throw new RuntimeException("Username already exist");
        }

        if (userRepository.findByEmail(user.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exist");
        }

        // encrypt password
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        System.out.println("Saving user to DB...");
        User saved = userRepository.save(user);
        System.out.println("Saved ID: " + saved.getId());

        System.out.println("Connected DB: " + mongoTemplate.getDb().getName());

        return "User Registered Successfully";
    }

    // Login
    public String login(User user) {
        User dbUser = userRepository.findByUsername(user.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(user.getPassword(), dbUser.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }

        return jwtUtil.generateToken(dbUser.getUsername());
    }
}

package com.example.demo.service;

import com.example.demo.entity.Role;
import com.example.demo.entity.User;
import com.example.demo.repository.RoleRepository;
import com.example.demo.repository.UserRepository;
import com.example.demo.payload.LoginRequest;
import com.example.demo.payload.JwtResponse;
import com.example.demo.security.JwtUtils;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtils jwtUtils;

    public String registerUser(User user) {
        if(userRepository.existsByEmail(user.getEmail())) {
            return "Error: Email already in use!";
        }

        // encode password
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        // assign default role
        Role role = roleRepository.findByRoleName("USER")
                .orElse(new Role(null, "USER"));
        user.setRole(role);

        userRepository.save(user);
        return "User registered successfully!";
    }

    public JwtResponse loginUser(LoginRequest request) {
        Optional<User> userOpt = userRepository.findByEmail(request.getEmail());
        if(userOpt.isEmpty()) throw new RuntimeException("Invalid email or password");

        User user = userOpt.get();

        if(!passwordEncoder.matches(request.getPassword(), user.getPassword()))
            throw new RuntimeException("Invalid email or password");

        String token = jwtUtils.generateToken(user.getEmail());

        return new JwtResponse(token, user.getUserId(), user.getUsername(), user.getEmail());
    }
}

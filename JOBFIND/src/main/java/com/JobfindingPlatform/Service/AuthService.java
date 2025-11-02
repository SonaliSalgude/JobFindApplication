package com.JobfindingPlatform.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.JobfindingPlatform.DTO.AuthResponseDTO;
import com.JobfindingPlatform.DTO.LoginRequestDTO;
import com.JobfindingPlatform.DTO.UserDTO;
import com.JobfindingPlatform.Entity.User;
import com.JobfindingPlatform.Repository.UserRepository;
import com.JobfindingPlatform.Security.JWTUtil;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JWTUtil jwtUtil;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationManager authenticationManager;

    // ✅ Register method
    public AuthResponseDTO register(UserDTO dto) {
        // Corrected method name to match repository convention
        if (userRepository.findByUserEmail(dto.getUserEmail()).isPresent()) {
            throw new RuntimeException("Email already exists");
        }

        User user = new User();
        user.setUserName(dto.getUserName());
        user.setUserEmail(dto.getUserEmail());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setRole(dto.getRole());
        userRepository.save(user);

        String token = jwtUtil.generateToken(user.getUserEmail(), user.getRole());
        return new AuthResponseDTO(token, "User registered successfully");

    }

    // ✅ Login method
    public AuthResponseDTO login(LoginRequestDTO dto) {
        // Authenticate user credentials
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(dto.getUserEmail(), dto.getPassword())
        );

        // Fetch the user from DB to get their role
        User user = userRepository.findByUserEmail(dto.getUserEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Generate token using email and role
        String token = jwtUtil.generateToken(user.getUserEmail(), user.getRole());

        // Return response
        return AuthResponseDTO.builder()
                .token(token)
                .userEmail(dto.getUserEmail())
                .message("Login successful")
                .build();
    }

}

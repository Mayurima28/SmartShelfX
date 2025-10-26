package com.mayurima.inventoryai.controller;

import com.mayurima.inventoryai.dto.FrontAuthRequest;
import com.mayurima.inventoryai.dto.LoginResponse;
import com.mayurima.inventoryai.dto.SignupRequest;
import com.mayurima.inventoryai.dto.UserResponse;
import com.mayurima.inventoryai.entity.Role;
import com.mayurima.inventoryai.entity.User;
import com.mayurima.inventoryai.repository.RoleRepository;
import com.mayurima.inventoryai.repository.UserRepository;
import com.mayurima.inventoryai.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
public class FrontendAuthController {

    @Autowired
    private AuthenticationManager authManager;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping("/api/login")
    public ResponseEntity<?> login(@RequestBody FrontAuthRequest req) {
        try {
            // frontend sends { username, password } where username maps to email in backend
            authManager.authenticate(new UsernamePasswordAuthenticationToken(req.getUsername(), req.getPassword()));
            
            // Get user details
            Optional<User> userOpt = userRepository.findByEmail(req.getUsername());
            if (userOpt.isEmpty()) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("User not found");
            }
            
            User user = userOpt.get();
            String token = jwtUtil.generateToken(user.getEmail());
            
            UserResponse userResponse = new UserResponse(
                user.getUserId().toString(),
                user.getName(),
                user.getEmail(),
                user.getCompanyName() != null ? user.getCompanyName() : "",
                user.getContactNumber() != null ? user.getContactNumber() : "",
                user.getRole() != null ? user.getRole().getRoleName() : "staff",
                user.getWarehouseLocation() != null ? user.getWarehouseLocation() : ""
            );
            
            return ResponseEntity.ok(new LoginResponse(token, userResponse));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials");
        }
    }

    @PostMapping("/api/signup")
    public ResponseEntity<?> signup(@RequestBody SignupRequest req) {
        // Check if user already exists
        if (userRepository.findByEmail(req.getEmail()).isPresent()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Email already registered");
        }

        // Create new user
        User user = new User();
        user.setName(req.getFullName());
        user.setEmail(req.getEmail());
        user.setPasswordHash(passwordEncoder.encode(req.getPassword()));
        user.setCompanyName(req.getCompanyName());
        user.setContactNumber(req.getContactNumber());
        user.setWarehouseLocation(req.getWarehouseLocation());

        // Assign role (default to staff if role not found)
        String roleName = req.getRole() != null ? req.getRole() : "staff";
        Optional<Role> roleOpt = roleRepository.findAll().stream()
            .filter(r -> roleName.equalsIgnoreCase(r.getRoleName()))
            .findFirst();
        
        if (roleOpt.isEmpty()) {
            // If role doesn't exist, try to find or create a default "staff" role
            Optional<Role> staffRole = roleRepository.findAll().stream()
                .filter(r -> "staff".equalsIgnoreCase(r.getRoleName()))
                .findFirst();
            staffRole.ifPresent(user::setRole);
        } else {
            user.setRole(roleOpt.get());
        }

        userRepository.save(user);

        // Generate token
        String token = jwtUtil.generateToken(user.getEmail());

        UserResponse userResponse = new UserResponse(
            user.getUserId().toString(),
            user.getName(),
            user.getEmail(),
            user.getCompanyName(),
            user.getContactNumber(),
            user.getRole() != null ? user.getRole().getRoleName() : "staff",
            user.getWarehouseLocation()
        );

        return ResponseEntity.ok(new LoginResponse(token, userResponse));
    }
}


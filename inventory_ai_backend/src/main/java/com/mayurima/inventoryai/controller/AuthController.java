package com.mayurima.inventoryai.controller;

import com.mayurima.inventoryai.dto.AuthRequest;
import com.mayurima.inventoryai.dto.AuthResponse;
import com.mayurima.inventoryai.entity.Role;
import com.mayurima.inventoryai.entity.User;
import com.mayurima.inventoryai.repository.RoleRepository;
import com.mayurima.inventoryai.repository.UserRepository;
import com.mayurima.inventoryai.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthenticationManager authManager;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/signup")
    public AuthResponse signup(@RequestBody AuthRequest req) {
        if (userRepository.findByEmail(req.getEmail()).isPresent()) {
            return new AuthResponse("ERROR: email already exists");
        }

        User user = new User();
        user.setEmail(req.getEmail());
        user.setPasswordHash(passwordEncoder.encode(req.getPassword()));
        user.setName(req.getEmail());

        // assign default role 'staff' if exists, else null
        Optional<Role> staffRole = roleRepository.findAll().stream().filter(r -> "staff".equalsIgnoreCase(r.getRoleName())).findFirst();
        staffRole.ifPresent(user::setRole);

        userRepository.save(user);
        String token = jwtUtil.generateToken(user.getEmail());
        return new AuthResponse(token);
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody AuthRequest req) {
        authManager.authenticate(new UsernamePasswordAuthenticationToken(req.getEmail(), req.getPassword()));
        String token = jwtUtil.generateToken(req.getEmail());
        return new AuthResponse(token);
    }
}

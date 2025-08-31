package com.abd.bank_auth_service.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import com.abd.bank_auth_service.dto.JwtResponse;
import com.abd.bank_auth_service.dto.LoginRequest;
import com.abd.bank_auth_service.dto.SignupRequest;
import com.abd.bank_auth_service.entity.AbdUser;
import com.abd.bank_auth_service.entity.Role;
import com.abd.bank_auth_service.security.JwtUtil;
import com.abd.bank_auth_service.service.UserService;

import java.util.Set;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UserService userService;

    @Autowired
    private JwtUtil jwtUtil;

    // -------------------- Signup --------------------
    @PostMapping("/signup")
    public AbdUser registerUser(@RequestBody SignupRequest signupRequest) {
        AbdUser user = new AbdUser();
        user.setUsername(signupRequest.getUsername());
        user.setEmail(signupRequest.getEmail());
        user.setPassword(signupRequest.getPassword());

        // role pass karenge (ROLE_USER, ROLE_ADMIN, etc.)
        AbdUser savedUser = userService.registerUser(user, signupRequest.getRole());

        return savedUser; // signup ke baad poora user detail return karega (role ke sath)
    }

    // -------------------- Login --------------------
    @PostMapping("/login")
    public JwtResponse loginUser(@RequestBody LoginRequest loginRequest) {

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequest.getUsername(),
                        loginRequest.getPassword()
                )
        );

        SecurityContextHolder.getContext().setAuthentication(authentication);

        String token = jwtUtil.generateToken(loginRequest.getUsername());

        // User ko fetch karte hain taaki response me role bhi bhej sake
        AbdUser user = userService.findByUsername(loginRequest.getUsername());

        // Role objects ko String list me convert karna (ex: ROLE_USER, ROLE_ADMIN)
        Set<String> roles = user.getRoles()
                .stream()
                .map(Role::getName)  // yahan Role entity ka "name" field use hoga
                .collect(Collectors.toSet());

        return new JwtResponse(
                token,
                "Bearer",
                user.getUsername(),
                user.getEmail(),
                roles   // ✅ ab yahan role names jayenge
        );
    }
}

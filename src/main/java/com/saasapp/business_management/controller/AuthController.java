package com.saasapp.business_management.controller;

import com.saasapp.business_management.entity.AppUser;
import com.saasapp.business_management.repository.AppUserRepository;
import com.saasapp.business_management.security.JwtUtil;
import com.saasapp.business_management.service.AppUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://127.0.0.1:5500")
public class AuthController {

    @Autowired
    private AppUserService appUserService;

    @Autowired
    private AppUserRepository appUserRepository;

    @Autowired
    private JwtUtil jwtUtil;

    // ✅ Sign-up
    @PostMapping("/signup")
    public ResponseEntity<?> signup(@RequestBody Map<String, String> body) {
        String name = body.get("name");
        String email = body.get("email");
        String password = body.get("password");

        String message = appUserService.signup(name, email, password);
        return ResponseEntity.ok(Map.of("message", message));
    }

    // ✅ Login (return JWT)
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody Map<String, String> body){
        String email = body.get("email");
        String password = body.get("password");

        String loginResult = appUserService.login(email, password);
        if (!loginResult.contains("success")) {
            return ResponseEntity.status(401).body("Invalid credentials");
        }

        String token = jwtUtil.generateToken(email, "USER"); // ✅ default role for now

        return ResponseEntity.ok("Login successful! JWT Token: " + token);
    }

}

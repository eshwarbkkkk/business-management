package com.saasapp.business_management.controller;

import com.saasapp.business_management.entity.AppUser;
import com.saasapp.business_management.repository.AppUserRepository;
import com.saasapp.business_management.service.AppUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://127.0.0.1.5500")
public class AuthController {
    @Autowired
    private AppUserService appUserService;

    @PostMapping("/signup")
    public ResponseEntity<String> signup(@RequestBody Map<String, String> body){
        String name = body.get("name");
        String email= body.get("email");
        String password = body.get("password");
        return ResponseEntity.ok(appUserService.signup(name,email,password));
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody Map<String, String> body){
        String email = body.get("email");
        String password = body.get("password");
        return ResponseEntity.ok(appUserService.login(email,password));
    }
}

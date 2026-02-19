package com.example.demo.controller;

import com.example.demo.dto.LoginRequest;
import com.example.demo.service.LdapAuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin")
public class AdminLoginController {

    private final LdapAuthService ldapAuthService;

    public AdminLoginController(LdapAuthService ldapAuthService) {
        this.ldapAuthService = ldapAuthService;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {

        boolean authenticated = ldapAuthService.authenticate(
                request.getUsername(),
                request.getPassword()
        );

        if (authenticated) {
            return ResponseEntity.ok("LDAP Authentication Successful");
        } else {
            return ResponseEntity.status(401).body("Invalid Credentials");
        }
    }
}


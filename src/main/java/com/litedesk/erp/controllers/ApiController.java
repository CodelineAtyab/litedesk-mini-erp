package com.litedesk.erp.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class ApiController {

    // 1. A public endpoint that anyone can hit
    @GetMapping("/")
    public String publicHome() {
        return "Welcome to the public home page! Go to /api/user to log in.";
    }

    // 2. A protected endpoint that returns the user's name and email
    @GetMapping({"/api/user", "/api/user/"})
    public ResponseEntity<?> getUserInfo(@AuthenticationPrincipal OAuth2User principal) {

        // Gracefully handle unauthenticated users instead of crashing
        if (principal == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("User is not authenticated. Please log in.");
        }

        // Extract attributes
        Map<String, Object> response = new HashMap<>();
        response.put("name", principal.getAttribute("name"));
        response.put("email", principal.getAttribute("email"));
        response.put("message", "Query strings like ?continue are automatically ignored!");

        return ResponseEntity.ok(response);
    }

    // 3. Another protected endpoint just to test routing
    @GetMapping("/api/secure-data")
    public String getSecureData(@AuthenticationPrincipal OAuth2User principal) {
        String firstName = principal.getAttribute("given_name");
        return "Hello " + firstName + ", this is highly secure data!";
    }
}
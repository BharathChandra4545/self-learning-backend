package com.klu.controller;

import com.klu.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController   // ✅ MUST
@RequestMapping("/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<String> login(
            @RequestParam String email,
            @RequestParam String password) {

        System.out.println("🔥 LOGIN HIT");

        try {
            String result = authService.login(email, password);

            return ResponseEntity.ok(result);   // ✅ IMPORTANT

        } catch (Exception e) {
            e.printStackTrace();

            return ResponseEntity
                    .badRequest()
                    .body(e.getMessage());   // ✅ NO STATIC STRING
        }
    }
}
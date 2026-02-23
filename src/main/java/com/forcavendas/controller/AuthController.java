package com.forcavendas.controller;

import com.forcavendas.dto.LoginRequest;
import com.forcavendas.dto.LoginResponse;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {

        // por enquanto mock simples
        if(request.getEmail().equals("admin@email.com")
                && request.getSenha().equals("123456")) {

            return new LoginResponse("TOKEN_FAKE_123");
        }

        throw new RuntimeException("Credenciais inválidas");
    }
}
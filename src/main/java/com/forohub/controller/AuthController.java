package com.forohub.controller;

import com.forohub.dto.DatosJWT;
import com.forohub.dto.DatosLogin;
import com.forohub.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<DatosJWT> login(@RequestBody @Valid DatosLogin datos) {
        String token = authService.login(datos.login(), datos.password());
        return ResponseEntity.ok(new DatosJWT(token));
    }
}

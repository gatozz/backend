package com.huertoHogar.backend.auth.controller;

import com.huertoHogar.backend.auth.dto.AuthResponse;
import com.huertoHogar.backend.auth.dto.LoginRequest;
import com.huertoHogar.backend.auth.dto.RegisterRequest;
import com.huertoHogar.backend.auth.service.AuthService;
// --- IMPORTS DE SWAGGER ---
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
// --------------------------
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
@Tag(name = "Autenticación", description = "Endpoints públicos y privados para gestión de acceso y registro de cuentas.")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Registrar Cliente", description = "Crea una nueva cuenta de usuario con rol de CLIENTE. Acceso público.")
    public AuthResponse register(@Valid @RequestBody RegisterRequest request) {
        return authService.register(request);
    }

    @PostMapping("/registerAdmin")
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Registrar Administrador", description = "Crea una nueva cuenta con privilegios de ADMINISTRADOR. Requiere estar autenticado como Admin previamente.")
    public AuthResponse registerAdmin(@Valid @RequestBody RegisterRequest request) {
        return authService.registerAdmin(request);
    }

    @PostMapping("/login")
    @ResponseStatus(HttpStatus.OK)
    @Operation(summary = "Iniciar Sesión", description = "Autentica las credenciales (email/password) y devuelve un Token JWT para acceso a recursos protegidos.")
    public AuthResponse login(@Valid @RequestBody LoginRequest request) {
        return authService.login(request);
    }
}
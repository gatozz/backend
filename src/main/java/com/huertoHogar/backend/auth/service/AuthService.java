package com.huertoHogar.backend.auth.service;

import com.huertoHogar.backend.auth.dto.AuthResponse;
import com.huertoHogar.backend.auth.dto.LoginRequest;
import com.huertoHogar.backend.auth.dto.RegisterRequest;
import com.huertoHogar.backend.auth.model.entity.Role;
import com.huertoHogar.backend.auth.model.entity.User;
import com.huertoHogar.backend.auth.model.enums.RoleName;
import com.huertoHogar.backend.auth.repository.RoleRepository;
import com.huertoHogar.backend.auth.repository.UserRepository;
import com.huertoHogar.backend.shared.exception.ResourceConflictException;
import com.huertoHogar.backend.shared.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    /**
     * Lógica para registrar un nuevo usuario.
     */
    public AuthResponse register(RegisterRequest request) {

        if (!request.confirmPassword().equals(request.password())) {
            throw new ResourceConflictException("Passwords don't match");
        }

        if (userRepository.existsByEmail(request.email())) {
            throw new ResourceConflictException("El email ya está en uso");
        }

        Role userRole = roleRepository.findByName(RoleName.ROLE_USER)
                .orElseThrow(() -> new ResourceNotFoundException("Error: Rol por defecto no encontrado."));

        User user = User.builder()
                .completeName(request.completeName())
                .email(request.email())
                .password(passwordEncoder.encode(request.password()))
                .roles(Set.of(userRole))
                .build();

        userRepository.save(user);

        String jwtToken = jwtService.generateToken(user);
        return new AuthResponse(jwtToken);
    }

    /**
     * Lógica para registrar un nuevo admin.
     */
    public AuthResponse registerAdmin(RegisterRequest request) {

        if (userRepository.existsByEmail(request.email())) {
            throw new ResourceConflictException("El email ya está en uso");
        }

        Role adminRole = roleRepository.findByName(RoleName.ROLE_ADMIN)
                .orElseThrow(() -> new ResourceNotFoundException("Error: Rol por defecto no encontrado."));

        User user = User.builder()
                .completeName(request.completeName())
                .email(request.email())
                .password(passwordEncoder.encode(request.password()))
                .roles(Set.of(adminRole))
                .build();

        userRepository.save(user);

        String jwtToken = jwtService.generateToken(user);
        return new AuthResponse(jwtToken);
    }

    /**
     * Lógica para autenticar (login) un usuario.
     */
    public AuthResponse login(LoginRequest request) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.email(),
                        request.password()
                )
        );

        User user = userRepository.findByEmail(request.email())
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado"));

        String jwtToken = jwtService.generateToken(user);
        return new AuthResponse(jwtToken);
    }
}
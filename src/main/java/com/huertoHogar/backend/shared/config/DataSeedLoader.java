package com.huertoHogar.backend.shared.config;

import com.huertoHogar.backend.auth.model.entity.Role;
import com.huertoHogar.backend.auth.model.entity.User;
import com.huertoHogar.backend.auth.model.enums.RoleName;
import com.huertoHogar.backend.auth.repository.RoleRepository;
import com.huertoHogar.backend.auth.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Set;

@Component
@RequiredArgsConstructor
public class DataSeedLoader implements CommandLineRunner {

    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {

        // --- CARGA DE ROLES ---
        RoleName[] roles = RoleName.values();
        for (RoleName roleName : roles) {
            if (roleRepository.findByName(roleName).isEmpty()) {
                roleRepository.save(new Role(roleName));
            }
        }

        // --- CARGA DE USUARIO ADMIN ---
        final String ADMIN_EMAIL = "admin@huertohogar.com";
        final String ADMIN_PASSWORD = "AdminSecure123";

        if (userRepository.findByEmail(ADMIN_EMAIL).isEmpty()) {

            Role adminRole = roleRepository.findByName(RoleName.ROLE_ADMIN)
                    .orElseThrow(() -> new RuntimeException("Error: Rol ADMIN no encontrado durante el seeding."));

            User adminUser = User.builder()
                    .completeName("Administrador") // Le puse un nombre más bonito
                    .email(ADMIN_EMAIL)
                    .password(passwordEncoder.encode(ADMIN_PASSWORD))
                    .roles(Set.of(adminRole))
                    .build();

            userRepository.save(adminUser);
            System.out.println("Administrador inicial creado. Email: " + ADMIN_EMAIL);
        }
    }
}
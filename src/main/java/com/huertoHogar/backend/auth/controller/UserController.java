package com.huertoHogar.backend.auth.controller;

import com.huertoHogar.backend.auth.dto.UserResponse;
import com.huertoHogar.backend.auth.dto.UserUpdate;
import com.huertoHogar.backend.auth.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
@Tag(name = "Gestión de Usuarios", description = "Operaciones CRUD para la administración de usuarios del sistema (Requiere Rol ADMIN).")
public class UserController {

    private final UserService userService;

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Listar usuarios", description = "Obtiene el listado completo de usuarios registrados en la base de datos.")
    public List<UserResponse> getAllUsers() {
        return userService.findAllUsers();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Buscar usuario por ID", description = "Recupera la información detallada de un usuario específico.")
    public UserResponse getUserById(@PathVariable Long id) {
        return userService.findUserById(id);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Actualizar usuario", description = "Modifica los datos permitidos (ej: nombre) de un usuario existente.")
    public UserResponse updateUser(@PathVariable Long id,
                                   @Valid @RequestBody UserUpdate userUpdate) {
        return userService.updateUser(id, userUpdate);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Eliminar usuario", description = "Borra permanentemente un usuario del sistema.")
    public void deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
    }
}
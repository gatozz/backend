package com.huertoHogar.backend.auth.dto;

public record UserResponse(

        Long id,
        String completeName,
        String email
) {}

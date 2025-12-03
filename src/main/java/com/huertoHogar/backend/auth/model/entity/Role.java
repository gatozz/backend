package com.huertoHogar.backend.auth.model.entity;

import com.huertoHogar.backend.auth.model.enums.RoleName;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.NaturalId;

/**
 * Representa la entidad principal para la gestión de Roles en la base de datos.
 * Define la estructura de la tabla 'roles' y sus propiedades.
 */
@Entity
@Table(name = "roles")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Role {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @NaturalId
    @Column(nullable = false, length = 30)
    private RoleName name;

    public Role(RoleName name) {
        this.name = name;
    }
}

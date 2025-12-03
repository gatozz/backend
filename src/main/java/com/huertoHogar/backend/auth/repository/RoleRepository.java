package com.huertoHogar.backend.auth.repository;

import com.huertoHogar.backend.auth.model.entity.Role;
import com.huertoHogar.backend.auth.model.enums.RoleName;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {

    Optional<Role> findByName(RoleName name);
}

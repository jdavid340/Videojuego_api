package com.videojuego.backend.repository;

import com.videojuego.backend.model.ERole;
import com.videojuego.backend.model.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role,Integer> {
    Optional<Role> findByRole(ERole role);


    //   Optional<Role> findByName(ERole name);
}

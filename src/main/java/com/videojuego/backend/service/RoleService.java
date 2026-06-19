package com.videojuego.backend.service;

import com.videojuego.backend.model.ERole;
import com.videojuego.backend.model.Role;
import com.videojuego.backend.repository.RoleRepository;

import java.util.Optional;

public class RoleService {

    RoleRepository roleRepository;

   /* public Role getRoleByName(ERole name) {
        return roleRepository.findByName(name)
                .orElseThrow(() -> new DataException("El Rol no fue encontrado: " + name));
    }*/


}

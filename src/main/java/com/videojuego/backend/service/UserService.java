package com.videojuego.backend.service;

import com.videojuego.backend.dto.RegisterRequest;
import com.videojuego.backend.dto.UserResponse;
import com.videojuego.backend.model.ERole;
import com.videojuego.backend.model.Role;
import com.videojuego.backend.model.User;
import com.videojuego.backend.repository.RoleRepository;
import com.videojuego.backend.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class UserService {

    private UserRepository userRepository;
    @Autowired
    private RoleRepository roleRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public boolean validateUserCredentials(String username, String password) {
        Optional<User> user = userRepository.findByUsername(username);
        if (user.isEmpty() || user.get().getPassword() == null) {
            return false;
        }
        return user.filter(u -> checkPassword(password, u.getPassword())).isPresent();

    }

    private boolean checkPassword(String rawPassword, String encryptedPassword) {

        return BCrypt.checkpw(rawPassword, encryptedPassword);
    }

    public User registerUser(RegisterRequest registerRequest) {
        if(userRepository.findByEmail(registerRequest.getEmail()).isPresent()) {
            throw new DataException("El email ya está en uso");
        }
        if(userRepository.findByUsername(registerRequest.getUsername()).isPresent()) {
            throw new DataException("El username ya está en uso");
        }

        User user = new User();
        user.setName(registerRequest.getName());
        user.setLastname(registerRequest.getLastname());
        user.setEmail(registerRequest.getEmail());
        user.setPhone(registerRequest.getPhone());
        user.setUsername(registerRequest.getUsername());
        user.setPassword(BCrypt.hashpw(registerRequest.getPassword(), BCrypt.gensalt()));

        Role clienteRole = (Role) roleRepository.findByRole(ERole.CLIENTE)
                .orElseThrow(() -> new RuntimeException("Rol no encontrado"));

        user.setRol(clienteRole);
     //   user.setRol(new Role(ERole.CLIENTE));
        return userRepository.save(user);
    }


    @Transactional
    public Optional<User> updateUser(String username,  RegisterRequest user){
        Optional<User> userFind = userRepository.findByUsername(username);

        if (userFind.isPresent()) {
            User existingUser = userFind.get();

            if (user.getEmail() != null && !user.getEmail().isEmpty()) {
                existingUser.setEmail(user.getEmail());
            }
            if (user.getName() != null && !user.getName().isEmpty()) {
                existingUser.setName(user.getName());
            }
            if (user.getLastname() != null && !user.getLastname().isEmpty()) {
                existingUser.setLastname(user.getLastname());
            }
            if (user.getPassword() != null && !user.getPassword().isEmpty()) {
                existingUser.setPassword(user.getPassword());
            }
            userRepository.save(existingUser);
            return Optional.of(existingUser);
        }
        return Optional.empty();
    }

    @Transactional
    public void deleteUser(String username){
        Optional<User> user = userRepository.findByUsername(username);
        if (user.isPresent()) {
            userRepository.deleteByUsername(username);
        } else {
            throw new RuntimeException("Usuario no encontrado");
        }
    }

    public Optional<UserResponse> getByUsername(String username) {
        return userRepository.findByUsername(username)
                .map(user -> new UserResponse(
                        user.getEmail(),
                        user.getLastname(),
                        user.getName(),
                        user.getPhone(),
                        user.getUsername()
                ));
    }


}

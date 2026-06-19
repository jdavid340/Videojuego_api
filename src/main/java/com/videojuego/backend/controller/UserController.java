package com.videojuego.backend.controller;

import com.videojuego.backend.dto.RegisterRequest;
import com.videojuego.backend.dto.UserResponse;
import com.videojuego.backend.model.User;
import com.videojuego.backend.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/user")
public class UserController {

    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/me")
    public ResponseEntity<?> getUserByUsername(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String usernameFind = authentication.getName();
        Optional<UserResponse> userResponse=userService.getByUsername(usernameFind);
        if (userResponse.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Usuario no encontrado");
        }else {
            return ResponseEntity.ok().body(userResponse);
        }

    }

    @PatchMapping("/update")
    public ResponseEntity<?> updateUser(@RequestBody RegisterRequest user) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();

        Optional<User> updatedUser = userService.updateUser(username, user);

        if (updatedUser.isPresent()) {
            return ResponseEntity.ok(updatedUser.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Usuario no encontrado");
        }
    }

    @DeleteMapping("/delete")
    public ResponseEntity<?> deleteUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();

        userService.deleteUser(username);
        return ResponseEntity.ok().build();
    }

}

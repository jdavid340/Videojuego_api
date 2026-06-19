package com.videojuego.backend.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.stereotype.Service;

import com.videojuego.backend.controller.AuthException;
import com.videojuego.backend.dto.AuthenticationResponse;
import com.videojuego.backend.dto.LoginRequest;
import com.videojuego.backend.model.User;
import com.videojuego.backend.repository.UserRepository;

@Service
public class AuthenticationService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private  JwtService jwtService;


    public AuthenticationResponse login(LoginRequest loginRequest) throws AuthenticationException {
        UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
                loginRequest.getUsername(), loginRequest.getPassword()
        );

        authenticationManager.authenticate(authToken);

        User user = userRepository.findByUsername(loginRequest.getUsername())
                .orElseThrow(() -> new AuthException("Usuario no encontrado"));

        String jwt = jwtService.generateToken(user, generateExtractCleans(user));

        return new AuthenticationResponse(jwt);
    }


    private Map<String, Object> generateExtractCleans(User user) {
        Map<String,Object> extraClain=new HashMap<>();
        System.out.println("User Name: " + user.getName());  
        System.out.println("User Role: " + user.getRole().getRole().name());  

        extraClain.put  ("name", user.getName());
        extraClain.put("role", user.getRole().getRole().name());
        return  extraClain;
    }
}

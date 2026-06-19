package com.videojuego.backend.security;

import com.videojuego.backend.model.User;
import com.videojuego.backend.repository.UserRepository;
import com.videojuego.backend.service.JwtService;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtParser;
import io.jsonwebtoken.JwtParserBuilder;
import io.jsonwebtoken.Jwts;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtService jwtService;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        String header = request.getHeader("Authorization");

        if (header==null || !header.startsWith("Bearer ")) {
            filterChain.doFilter(request,response);
            return;
        }
        String jwt= header.split(" ")[1];

        String username=jwtService.extractUsername(jwt);

        User user=userRepository.findByUsername(username).get();

        UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(username, null, user.getAuthorities());  // No usamos credenciales explícitas aquí, pero podrías usar roles si es necesario
        SecurityContextHolder.getContext().setAuthentication(authentication);

        filterChain.doFilter(request,response);

        }

    }



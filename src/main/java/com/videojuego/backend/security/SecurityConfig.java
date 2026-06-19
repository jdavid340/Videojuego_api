package com.videojuego.backend.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import static org.springframework.security.config.Customizer.withDefaults;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

   /* @Autowired
    @Lazy
    private UserDetailsService customUserDetailsService;

    /*@Bean
    public NoOpPasswordEncoder passwordEncoder() {
        return (NoOpPasswordEncoder) NoOpPasswordEncoder.getInstance();
    }

    @Bean
    public AuthenticationManager authenticationManager(HttpSecurity http) throws Exception {
        AuthenticationManagerBuilder authenticationManagerBuilder =
                http.getSharedObject(AuthenticationManagerBuilder.class);

        authenticationManagerBuilder.userDetailsService(customUserDetailsService)
                .passwordEncoder(passwordEncoder());  // Usar el PasswordEncoder configurado

        return  authenticationManagerBuilder.build();
    }*/

    @Autowired
    private AuthenticationProvider authenticationProvider;

    @Autowired
    private JwtAuthenticationFilter jwtAuthenticationFilter;

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {
        return httpSecurity
                .csrf(config -> config.disable())  // Deshabilitamos CSRF para que no interfiera en solicitudes de tipo POST
                .authenticationProvider(authenticationProvider)
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class)
                .authorizeHttpRequests(auth -> {
                    auth.requestMatchers(HttpMethod.POST,"/auth/**").permitAll();
                    auth.requestMatchers("/error").permitAll();
                    auth.requestMatchers(HttpMethod.GET,"/game/**").authenticated();
                    auth.requestMatchers(HttpMethod.POST, "/game/**").hasAnyRole("ADMIN", "EMPLOYEE");  // POST: Solo ADMIN y EMPLOYEE
                    auth.requestMatchers(HttpMethod.PUT, "/game/**").hasAnyRole("ADMIN", "EMPLOYEE") ; // PUT: Solo ADMIN y EMPLOYEE
                    auth.requestMatchers(HttpMethod.DELETE, "/game/**").hasAnyRole("ADMIN", "EMPLOYEE");  // DELETE: Solo ADMIN y EMPLOYEE

                    auth.anyRequest().authenticated();  // Requiere autenticación para cualquier otro endpoint
                })
                .sessionManagement(session -> {
                    session.sessionCreationPolicy(SessionCreationPolicy.STATELESS);  // Sin sesión de usuario, cada solicitud es independiente
                })
                .httpBasic(withDefaults())
         //
                .build();
    }



/*
    @Bean
    public UserDetailsService userDetailsService() {
        // Definimos el usuario en memoria
        UserDetails user = User.withDefaultPasswordEncoder()  // Método de codificación de contraseñas (No recomendado en producción)
                .username("admin")
                .password("password")
                .roles("USER", "ADMIN")  // Roles sin el prefijo ROLE_
                .build();

        // Creamos un servicio de usuarios en memoria
        return new InMemoryUserDetailsManager(user);
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.csrf(csrf -> csrf.setBuilder())
                .authorizeHttpRequests(authorizeRequests ->
                        authorizeRequests
                                .requestMatchers("/api/greeting").permitAll()  // Permitir acceso a /api/greeting sin autenticación
                                .requestMatchers("/admin/**").hasRole("ADMIN")  // Requiere el rol ADMIN para acceso a /admin
                                .requestMatchers("/user/**").hasRole("USER")    // Requiere el rol USER para acceso a /user
                                .requestMatchers("/public/**").permitAll()      // Permitir acceso a /public sin autenticación
                                .requestMatchers("/login").permitAll()          // Página de login sin autenticación
                                .anyRequest().authenticated()                   // Cualquier otro endpoint requiere autenticación
                )
                .formLogin(withDefaults())  // Habilita la autenticación por formulario
                .httpBasic(withDefaults()); // Habilita la autenticación básica

        return http.build();

        @Bean
        public PasswordEncoder passwordEncoder() {
            return NoOpPasswordEncoder.getInstance();
        }


        @Bean
        public  AuthenticationManager authenticationManager(HttpSecurity httpSecurity){
            return h
    }
    }
*/


}

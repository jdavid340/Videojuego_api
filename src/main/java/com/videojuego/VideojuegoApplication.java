package com.videojuego;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import javax.sql.DataSource;
import java.sql.Connection;

@SpringBootApplication
@ComponentScan(basePackages = "com.videojuego.backend")
public class VideojuegoApplication {

	public static void main(String[] args) {
		SpringApplication.run(VideojuegoApplication.class, args);
	}


 	@Autowired
	private PasswordEncoder passwordEncoder;

	@Bean
	public CommandLineRunner createPassword(){
		return args -> {
			System.out.println(passwordEncoder.encode("1234"));
		};
	}

	/*@Bean
	CommandLineRunner init(UserRepository userRepository, RoleRepository roleRepository, BCryptPasswordEncoder passwordEncoder) {
			return args -> {
				Role adminRole = roleRepository.findByName(ERole.ADMINISTRADOR).orElseGet(() -> {
					Role role = new Role(ERole.ADMINISTRADOR);
					return roleRepository.save(role);
				});

				Role employeeRole = roleRepository.findByName(ERole.EMPLEADO).orElseGet(() -> {
					Role role = new Role(ERole.EMPLEADO);
					return roleRepository.save(role);
				});

				Role supervisorRole = roleRepository.findByName(ERole.CLIENTE).orElseGet(() -> {
					Role role = new Role(ERole.CLIENTE);
					return roleRepository.save(role);
				});

				// Crear usuarios predeterminados (admin y empleado)
				createUserIfNotExist(userRepository, passwordEncoder, "admin", "admin123", adminRole);
				createUserIfNotExist(userRepository, passwordEncoder, "empleado", "empleado123", employeeRole);
				createUserIfNotExist(userRepository, passwordEncoder, "supervisor", "supervisor123", supervisorRole);
			};

	}*/


}

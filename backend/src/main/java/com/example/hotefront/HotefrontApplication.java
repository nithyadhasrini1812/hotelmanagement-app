package com.example.hotefront;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.example.hotefront.Modal.User;
import com.example.hotefront.Repository.UserRepository;

@SpringBootApplication
public class HotefrontApplication {

	public static void main(String[] args) {
		SpringApplication.run(HotefrontApplication.class, args);
	}


@Bean
	CommandLineRunner createAdmin(UserRepository userRepository, PasswordEncoder passwordEncoder,
			@Value("${app.admin.password}") String adminPassword) {
		return args -> {
			if (!userRepository.existsByUsername("admin")) {
				userRepository.save(new User("admin", passwordEncoder.encode(adminPassword), "ADMIN"));
			}
		};
	}


}

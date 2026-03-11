package com.bib.ojt.system.config;

import com.bib.ojt.system.persistence.dao.role.RoleRepository;
import com.bib.ojt.system.persistence.dao.user.CustomUserRepository;
import com.bib.ojt.system.persistence.entity.CustomUser;
import com.bib.ojt.system.persistence.entity.Role;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

@Configuration
public class DataInitializer {
    @Bean
    CommandLineRunner initData(
            CustomUserRepository customUserRepository,
            RoleRepository roleRepository,
            PasswordEncoder passwordEncoder
    ) {
        return args -> {
            Role adminRole = roleRepository.findByName("ADMIN")
                    .orElseGet(() -> roleRepository.save(new Role(null, "ADMIN")));

            Role userRole = roleRepository.findByName("USER")
                    .orElseGet(() -> roleRepository.save(new Role(null, "USER")));

            CustomUser admin = customUserRepository.findByUsername("admin")
                    .orElseGet(() -> customUserRepository.save(
                            CustomUser.builder()
                                    .username("admin")
                                    .password(passwordEncoder.encode("admin123"))
                                    .role(adminRole)
                                    .build()));
            System.out.println("User 'admin' created!");

            CustomUser user = customUserRepository.findByUsername("user")
                    .orElseGet(() -> customUserRepository.save(
                            CustomUser.builder()
                                    .username("user")
                                    .password(passwordEncoder.encode("user123"))
                                    .role(userRole)
                                    .build()
                    ));
            System.out.println("User 'user' created!");
        };
    }
}
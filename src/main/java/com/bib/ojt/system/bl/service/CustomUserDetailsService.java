package com.bib.ojt.system.bl.service;

import com.bib.ojt.system.persistence.dao.user.CustomUserRepository;
import com.bib.ojt.system.persistence.entity.CustomUser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final CustomUserRepository customUserRepository;

    @Autowired
    public CustomUserDetailsService(CustomUserRepository customUserRepository) {
        this.customUserRepository = customUserRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        CustomUser customUser = customUserRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not Found"));

        return User
                .withUsername(username)
                .password(customUser.getPassword())
                .roles(customUser.getRole().getName())
                .build();
    }
}
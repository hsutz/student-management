package com.bib.ojt.system.persistence.dao.user;

import com.bib.ojt.system.persistence.entity.CustomUser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CustomUserRepository extends JpaRepository<CustomUser, Long> {
    Optional<CustomUser> findByUsername(String username);

//    CharSequence findByUsername(String admin);
}

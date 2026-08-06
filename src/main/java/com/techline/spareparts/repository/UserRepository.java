package com.techline.spareparts.repository;

import com.techline.spareparts.entity.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<AppUser, Long> {
    Optional<AppUser> findByUsername(String username);
    Optional<AppUser> findFirstByEmailIgnoreCase(String email);
    List<AppUser> findByRole(String role);
}


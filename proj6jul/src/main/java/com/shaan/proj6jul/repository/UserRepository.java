package com.shaan.proj6jul.repository;

import com.shaan.proj6jul.entity.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;   // ✅ Correct

public interface UserRepository extends JpaRepository<AppUser, Long> {

    Optional<AppUser> findByUsername(String username);

}
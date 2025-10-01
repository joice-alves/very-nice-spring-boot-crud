package com.dazz.crud.infrastructure.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dazz.crud.infrastructure.entities.User;

import jakarta.transaction.Transactional;

public interface UserRepository extends JpaRepository<User, Integer>{
    
    Optional<User> findByEmail (String email);

    @Transactional
    void deleteByEmail(String email);
}

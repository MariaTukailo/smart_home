package com.example.smarthome.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.smarthome.entity.User;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {
    public Optional<User> findUserByUsername(String username);
}

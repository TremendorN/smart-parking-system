package com.example.smartparking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.smartparking.model.User;

public interface UserRepository extends JpaRepository<User, Long> {}

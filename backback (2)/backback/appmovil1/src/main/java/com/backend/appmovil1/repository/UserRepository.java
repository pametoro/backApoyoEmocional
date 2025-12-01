package com.backend.appmovil1.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.backend.appmovil1.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
}

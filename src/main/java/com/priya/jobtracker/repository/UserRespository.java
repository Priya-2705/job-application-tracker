package com.priya.jobtracker.repository;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.priya.jobtracker.entity.User;

public interface UserRespository extends JpaRepository<User, Long> {
	
	Optional<User> findByEmail(String email);
	Page<User> findAll(Pageable pageable);
	boolean existsByEmail(String email);
}
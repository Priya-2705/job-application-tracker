package com.priya.jobtracker.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.priya.jobtracker.dto.UserRequest;
import com.priya.jobtracker.dto.UserResponse;
import com.priya.jobtracker.entity.User;
import com.priya.jobtracker.repository.UserRespository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {

	private final UserRespository userRepository;
	private final PasswordEncoder passwordEncoder;
	
	public UserResponse createUser(UserRequest request) {
		if (userRepository.existsByEmail(request.getEmail())) {
			throw new RuntimeException("Email already exists");
		}
		User user = new User();
		user.setEmail(request.getEmail());
		user.setPassword(passwordEncoder.encode(request.getPassword()));
		user = userRepository.save(user);
		
		UserResponse response = new UserResponse();
		response.setId(user.getId());
		response.setEmail(user.getEmail());
		return response;
	}
	
	public Page<UserResponse> getAllUsers(Pageable pageable) {
		return userRepository.findAll(pageable).map(user -> {
			UserResponse response = new UserResponse();
			response.setId(user.getId());
			response.setEmail(user.getEmail());
			return response;
		});
	}
	
	public UserResponse getUser(Long id) {
		User user = userRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("User not found"));
		UserResponse response = new UserResponse();
		response.setId(user.getId());
		response.setEmail(user.getEmail());
		return response;
	}
}
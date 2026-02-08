package com.example.demo.service;

import org.springframework.stereotype.Service;

import com.example.demo.exception.ResourceNotFoundException;

@Service
public class UserService {

	public String getUserById(Long id) {
		if (id <= 0) {
			throw new ResourceNotFoundException("User not found with id " + id);
		}
		return "User-" + id;
	}
}

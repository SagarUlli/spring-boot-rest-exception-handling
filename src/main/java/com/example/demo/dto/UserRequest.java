package com.example.demo.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class UserRequest {

	@NotBlank(message = "Name is required")
	private String name;

	@Min(value = 18, message = "Age must be 18 or above")
	private int age;
}

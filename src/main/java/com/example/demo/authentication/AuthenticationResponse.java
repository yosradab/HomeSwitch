package com.example.demo.authentication;

import com.example.demo.entities.User;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

	@Data
	@Builder
	@AllArgsConstructor
	@NoArgsConstructor
	public class AuthenticationResponse {
	    private String token;
	    private User user;
	}


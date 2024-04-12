package com.example.demo.utils;

import javax.validation.constraints.NotBlank;

import lombok.Data;


	@Data
	public class ForgotPasswordDto {
	    @NotBlank
	    private String email;
	}


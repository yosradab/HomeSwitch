package com.example.demo.authentication;

import com.example.demo.entities.RoleType;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RegisterRequest {



    private String firstname;
    private String lastname;
    private String email;
    private String password;
    private RoleType role;
    private String address;
    private String photo;
    private String cin;
	public String description;
	
}

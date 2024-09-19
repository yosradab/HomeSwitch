package com.example.demo.authentication;


import org.apache.commons.lang3.RandomStringUtils;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Interfaces.IUserService;
import com.example.demo.Repositories.UserRepository;
import com.example.demo.entities.User;
import com.example.demo.services.EmailServiceImpl;
import com.example.demo.utils.ForgotPasswordDto;

import lombok.RequiredArgsConstructor;



	@Service
	@RequiredArgsConstructor
	public class ForgotPasswordService {
	    @Autowired
	    private UserRepository userRepository;
	    @Autowired
	    private IUserService userService;
	    @Autowired
	    private EmailServiceImpl emailService;

	    public void resetPassword(ForgotPasswordDto forgotPasswordDto) {
	        User user = userRepository.findByEmail(forgotPasswordDto.getEmail()).get();
	       // if (user == null) {
	           //throw new UserNotFoundException("User not found");
	       // }

	        // generate new password
	        String newPassword = generateNewPassword();

	        // update user password
	        userService.updatePassword(user.getId(), newPassword);

	        // send password reset email
	        sendPasswordResetEmail(user.getEmail(), newPassword);
	    }

	    String generateNewPassword() {
	        // generate new password
	        //random password that consists of 10 alphanumeric characters
	        String newPassword = RandomStringUtils.randomAlphanumeric(10);
	        return newPassword;
	    }

	    void sendPasswordResetEmail(String email, String newPassword) {
	        // send password reset email
	        emailService.sendSimpleEmail(email, "Password Reset","Your new password is: " + newPassword);
	    }
	}


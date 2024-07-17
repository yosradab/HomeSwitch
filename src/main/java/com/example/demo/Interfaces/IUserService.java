package com.example.demo.Interfaces;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpHeaders;

import com.example.demo.entities.Client;
import com.example.demo.entities.User;
import com.example.demo.utils.PagingResponse;


public interface IUserService {

	List<User> retrieveAllUsers();

	User retrieveUser(Integer id);

	User updateUser(User user);

	User addUser(User user);

	void removeUser(Integer id);

    public void updatePassword(Integer userId, String newPassword);

	PagingResponse get3(Specification<User> spec, HttpHeaders headers, Sort sort);

	User attachUser(User user);








}

package com.example.demo.Interfaces;

import java.util.List;

import com.example.demo.entities.Admin;

public interface IAdminService {

	Admin addAdmin(Admin admin);

	void deleteAdmin(Long id);

	List<Admin> getAllAdmins();

	

}

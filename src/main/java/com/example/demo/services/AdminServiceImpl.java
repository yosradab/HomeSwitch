package com.example.demo.services;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Interfaces.IAdminService;
import com.example.demo.Repositories.AdminRepository;
import com.example.demo.entities.Admin;



@Service
public class AdminServiceImpl implements IAdminService {
	
	 @Autowired
	AdminRepository ar;

	 @Override
	    public Admin addAdmin (Admin  admin) {
	   
	        return ar.save(admin);
	    }
	 	 @Override
	    public void deleteAdmin(Long id) {
		 ar.deleteById(id);
	    }
		@Override
	    public List<Admin> getAllAdmins() {
	        return ar.findAll();
	    }


}


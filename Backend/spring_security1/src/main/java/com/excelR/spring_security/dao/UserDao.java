package com.excelR.spring_security.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Repository;

import com.excelR.spring_security.Repository.UserRepo;
import com.excelR.spring_security.entity.User;

@Repository

public class UserDao {
	@Autowired
	UserRepo repo;
	@Autowired
	PasswordEncoder encoder;
	
	
	public User saveUser(User user) {
		 user.setPassword(encoder.encode(user.getPassword()));
		return repo.save(user);
	}

}

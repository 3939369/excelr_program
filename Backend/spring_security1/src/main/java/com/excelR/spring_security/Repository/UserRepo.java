package com.excelR.spring_security.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.excelR.spring_security.entity.User;

public interface UserRepo extends JpaRepository <User,Integer>{

}

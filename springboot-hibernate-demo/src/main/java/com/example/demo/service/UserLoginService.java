package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.entity.Employee;
import com.example.demo.entity.UserLogin;
import com.example.demo.repository.UserLoginRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional

public class UserLoginService {
	@Autowired
	private UserLoginRepository userLoginRepository;
	
	 
	 public UserLogin findUserByLoginInfo(@Param("loginid") String loginId,@Param("passCode") String passCode){
		 System.out.println("Logiid:"+loginId);
		 System.out.println("passCode:"+passCode);
	        return userLoginRepository.findUserByLoginInfo(loginId,passCode)
	                .orElseThrow(() -> new RuntimeException("UserLogin not found with loginId: " + loginId));
	    }
	 
	 public UserLogin getEmployeeById(Long id) {
	        return userLoginRepository.findById(id)
	                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));
	    }

	 
	

}

package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.UserLogin;
import com.example.demo.service.UserLoginService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/userlogin")
@RequiredArgsConstructor
public class UserLoginController {
	@Autowired
    private final UserLoginService userLoginService;

	  // GET all employees
	@GetMapping("/{u},{p}")
    public ResponseEntity<UserLogin> getAllEmployees(@PathVariable String u,@PathVariable String p) {
		System.out.println("loginid  :: "+u);
		System.out.println("passcode :: "+p);
        return ResponseEntity.ok(userLoginService.findUserByLoginInfo(u,p));
    }

}

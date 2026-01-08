package com.example.ProjectAllocation.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.ProjectAllocation.Bean.AppUser;
import com.example.ProjectAllocation.Service.UserService;

@RestController
public class UserController {
	
	@GetMapping("/hello")
	public String Hello() {
		
		return "Hello";
	}
	
	@Autowired
	private UserService ser;
	
	@PostMapping("/register")
	public AppUser register(@RequestBody AppUser user) {
		return ser.saveUser(user);
	}
	

}

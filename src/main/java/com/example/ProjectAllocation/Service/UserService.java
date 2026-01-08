package com.example.ProjectAllocation.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.ProjectAllocation.Bean.AppUser;
import com.example.ProjectAllocation.Repo.UserRepository;



@Service
public class UserService {
	
	@Autowired
	private UserRepository repo;
	private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);
	
	
	public AppUser saveUser(AppUser user) {
		
		user.setPassword(encoder.encode(user.getPassword()));
		System.out.println(user.getPassword());
		return repo.save(user);
	}

}

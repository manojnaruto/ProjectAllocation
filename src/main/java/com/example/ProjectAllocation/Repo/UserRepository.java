package com.example.ProjectAllocation.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Repository;

import com.example.ProjectAllocation.Bean.AppUser;

public interface UserRepository extends JpaRepository<AppUser,Integer> {
	
	AppUser findByUsername(String username); 

}

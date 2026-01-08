package com.example.ProjectAllocation.Controller;

import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

import com.example.ProjectAllocation.Bean.Student;

import jakarta.servlet.http.HttpServletRequest;

import java.util.*;

@RestController
public class StudentController {
	
	List<Student> sts = new ArrayList<>(List.of(
			new Student(1, "Navin","Java"),
			new Student(2,"Kiran", "BlockChain")
			
			)
			);
	
	@GetMapping("/token")
	public CsrfToken getcsrf(HttpServletRequest req)
	{
		return (CsrfToken) req.getAttribute("_csrf");
	}
	@GetMapping("/get")
	public List<Student> getStudents(){
		return sts;
	}
	
	
	@PostMapping("/add")
	public void addStudent(@RequestBody Student st) {
		
		sts.add(st);
	}
	
	
	
	

}

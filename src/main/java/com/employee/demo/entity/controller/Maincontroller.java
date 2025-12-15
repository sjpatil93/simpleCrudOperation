package com.employee.demo.entity.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.employee.demo.entity.Information;
import com.employee.demo.entity.Student;
import com.employee.demo.repository.repository;

@RestController
@RequestMapping("/data")
@CrossOrigin(origins = "http://localhost:5173", allowCredentials = "true")
public class Maincontroller {
	@Autowired
	private repository repo;
	@PostMapping("/post")
	public String addData(@RequestBody Information info){
		System.out.println("Received Info: " + info);
		System.out.println();
		repo.save(info);
		return "Login successfull";
		
	}
	@PostMapping("/addAll")
	public List<Student> addAllData(@RequestBody List<Student> student){
		student.addAll(student);
		return student;
		
	}
	@GetMapping("/get")
	public List<Information> getinfo(){
		return repo.findAll();
		
	}

}

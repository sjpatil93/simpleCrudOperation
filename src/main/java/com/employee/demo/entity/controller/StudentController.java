package com.employee.demo.entity.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.employee.demo.entity.Student;
import com.employee.demo.services.ServiceImpl;

@RestController
@RequestMapping("/student")
public class StudentController {
	@Autowired
	private ServiceImpl impl;

	@PostMapping("/add")
	public Student addData(@RequestBody Student student) {
		return impl.addData(student);

	}

	@PutMapping("/update/{id}")
	public Student updateData(@PathVariable long id,@RequestBody Student student) {
		student.setId(id);
		return impl.updateData(student);

	}

	@PostMapping("/addAll")
	public List<Student> addAllData(@RequestBody List<Student> student) {
		return impl.addAllData(student);

	}
	
	@GetMapping("/getAll")
	public List<Student> getAll(){
		return impl.getAll();
		
	}
	@GetMapping("/getbyid/{id}")
	public Optional<Student> getById(@PathVariable long id){
		return impl.getById(id);
		
	}
	
	@GetMapping("/getbyname/{name}")
	public List<Student> getByName(@PathVariable String name){
		return impl.getByName(name);
		
	}
	@DeleteMapping("/delete/{id}")
	public String deleteData(@PathVariable long id) {
		return impl.deleteData(id);
		
	}
	
	@DeleteMapping("/deleteAll")
	public String deleteAll(){
		return impl.deleteAll();
		
	}
	

}

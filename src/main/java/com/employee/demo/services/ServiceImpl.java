package com.employee.demo.services;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.employee.demo.entity.Student;
import com.employee.demo.repository.StudentRepository;
@Service
public class ServiceImpl implements Services{
	@Autowired
	private StudentRepository repository;

	@Override
	public Student addData(Student student) {
		
		return repository.save(student);
	}
	
	@Override
	public List<Student> addAllData(List<Student> student) {
		
		return repository.saveAll(student);
	}
	
	@Override
	public Student updateData(Student student) {
		
		return repository.save(student);
	}
	
	@Override
	public List<Student> getAll(){
		return repository.findAll();
		
	}

	@Override
	public Optional<Student> getById(long rollno) {
				return repository.findById(rollno);
	}

	

	@Override
	public String deleteData(long rollno) {
		
		repository.deleteById(rollno);
		return "deleted successfully";
		
	}

	@Override
	public String deleteAll() {
		
		repository.deleteAll(getAll());
		return "all data deleted successfully";
	}

	@Override
	public List<Student> getByName(String name) {
	
		return repository.findByName(name);
	}

	

}

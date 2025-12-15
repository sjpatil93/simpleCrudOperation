package com.employee.demo.services;

import java.util.List;
import java.util.Optional;

import com.employee.demo.entity.Student;

public interface Services {
	public Student addData(Student student);
	public List<Student> addAllData(List<Student> student);
	public Optional<Student> getById(long rollno);
	public Student updateData(Student student);
	public String deleteData(long rollno);
	public List<Student> getAll();
	public String deleteAll();
	public List<Student> getByName(String name);

}

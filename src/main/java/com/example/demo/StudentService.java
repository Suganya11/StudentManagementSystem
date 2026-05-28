package com.example.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
	@Autowired
	StudentRepository repo;
	
	public Student create(Student stu)
	{
		return repo.save(stu);
	}
	public List<Student> getAll()
	{
		return repo.findAll();
		}
	
	
	public Student getById(int id)
	{
		return repo.findById(id).orElseThrow(()->new StudentNotFoundException("Student not found"));
	}
	
	public void deleteById(int id)
	{
		 repo.deleteById(id);
	}
	public void deleteAll()
	{
		repo.deleteAll();
	}
	public Student updatebyid(int id,Student old)
	{
	
	Student newStu=repo.findById(id).orElse(null);
	newStu.setName(old.getName());
	newStu.setEmail(old.getEmail());
	newStu.setDob(old.getDob());
	newStu.setDept(old.getDept());
	return repo.save(newStu);
	
	}
}

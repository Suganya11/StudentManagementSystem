package com.example.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/student")
public class StudentController {
	@Autowired
	StudentService service;
	
	@PostMapping("/create")
	public Student create(@Valid @RequestBody Student stu)
	{
	 return service.create(stu);	
	}
	
	
	@GetMapping("/getAll")
	public List<Student> getAll()
	{
		return service.getAll();
	}
	
	@GetMapping("/getbyid/{id}")
	public Student getById(@PathVariable int id)
	{
		return service.getById(id);
	
	}
	
	
	@DeleteMapping("/deletebyid/{id}")
	public void deleteById(@PathVariable int id)
	{
		service.deleteById(id);
	}
	
	@DeleteMapping("/deleteAll")
	public void deleteAll() {
		service.deleteAll();
	}
	
	@PutMapping("/update/{id}")
	public Student update(@PathVariable int id,@Valid @RequestBody Student stu)
	{
		return service.updatebyid(id, stu);
	}

}

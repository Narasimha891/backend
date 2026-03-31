package com.klu.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import com.klu.model.Student;
import com.klu.service.StudentManager;

@RestController
@RequestMapping("/dbcrud")
@ResponseBody
public class StudentController 
{
	@Autowired
	StudentManager sm;
	@PostMapping("/insert")
	public String insert(@RequestBody Student s2)
	{	
		return sm.insertData(s2);
}
	@GetMapping("/getbyid/{sid}")
	public Student getById() {
		return null;
	}}

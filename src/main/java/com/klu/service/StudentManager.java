package com.klu.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klu.model.Student;
import com.klu.repository.StudentRepository;
@Service

public class StudentManager 
{
	@Autowired
	StudentRepository sr;
	public String insertData(Student s1)
	{
		sr.save(s1);
		return "insertion was done successfully";
	}
	public void getDataById(Long sid)
	{
		Optional<Student> s2 = sr.findById(sid);
		if(s2.isPresent())
		{
			s2.get();
		}
		else
		{
			throw new RuntimeException("Student reccord not exist:"+sid);
		}
	}
}
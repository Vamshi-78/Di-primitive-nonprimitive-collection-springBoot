package com.klu.model;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.klu.service.Course;
@Component
public class Student 
{
	@Autowired
	Course c1;
	@Value("1234")
	int sid;
	@Value("Hari")
	String sname;
	@Value("M")
	char gender;
	@Value("80.69")
	float marks;
	@Value("70.59")
	double avg_marks;
	@Value("TRUE")
	boolean active;
	@Value("#{'C-Lang,java,Python'.split(',')}")
	List<String> fsubjects;
	public void display() {
	System.out.println("Student Details are:");
	System.out.println("id:"+sid);
	System.out.println("name:"+sname);
	System.out.println("gender:"+gender);
	System.out.println("marks:"+marks);
	System.out.println("average marks:"+avg_marks);
	System.out.println("fav subject:"+fsubjects);
	System.out.println("course name:"+c1.getCourseName());
	}
}

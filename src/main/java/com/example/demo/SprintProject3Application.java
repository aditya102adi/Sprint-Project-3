package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SprintProject3Application {

	public static void main(String[] args) {
		
		ApplicationContext ioc = SpringApplication.run(SprintProject3Application.class, args);
		
		Student student = ioc.getBean(Student.class);
		Laptop laptop = ioc.getBean(Laptop.class);
		
		student.setName("Aditya");
		student.setAge("25");
		
		laptop.setName("Asus Vivobook");
		
		student.study();
		student.useLaptop();
	}

}

package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Student {
	
	private String name;
	private String age;
	private Laptop laptop;
	
	public Student() {
		
	}

	@Autowired
	public Student(Laptop laptop) {
		this.laptop = laptop;
	}

	public Student(String name, String age, Laptop laptop) {
		this.name = name;
		this.age = age;
		this.laptop = laptop;
	}
	
	public void study() {
		System.out.println(name + " is Studying");
	}
	
	public void useLaptop() {
		laptop.working(name);
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAge() {
		return age;
	}

	public void setAge(String age) {
		this.age = age;
	}

	public Laptop getLaptop() {
		return laptop;
	}

	public void setLaptop(Laptop laptop) {
		this.laptop = laptop;
	}
	
}

package com.example.demo;

import org.springframework.stereotype.Component;

@Component
public class Laptop {
	
	private String name;
	
	public Laptop() {
		
	}
	
	public void working(String name) {
		System.out.println(name + " is working on Laptop");
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	
	
}

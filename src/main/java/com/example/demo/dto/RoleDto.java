package com.example.demo.dto;

import jakarta.validation.constraints.NotBlank;

public class RoleDto 
{
	int id;
	
	@NotBlank(message="name should not blank")
	String name;
	
	

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	
	

}

package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.RoleDto;
import com.example.demo.exception.APIResponse;
import com.example.demo.service.RoleService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/roles")
public class RoleController 
{
	
	@Autowired
	RoleService service;
	
	@PostMapping("")
	public ResponseEntity<RoleDto> addRole(@Valid @RequestBody RoleDto dto) 
	{
		
		RoleDto RoleDto = service.addRole(dto);
		
		return new ResponseEntity<>(RoleDto,HttpStatus.CREATED);
		
	}
	
	@GetMapping("")
	public ResponseEntity<List<RoleDto>> allStudent() 
	{
		
		List<RoleDto> RoleDtos = service.roles();
		
		return new ResponseEntity<>(RoleDtos,HttpStatus.OK);
		
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<RoleDto> roleById(@PathVariable("id") int id) 
	{
		
		RoleDto dto = service.role(id);
		
		return new ResponseEntity<>(dto,HttpStatus.OK);
		
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<RoleDto> updateRole(@RequestBody RoleDto dto,@PathVariable("id") int id) 
	{
		
		RoleDto updateDto = service.updateRole(dto, id);
		
		return new ResponseEntity<>(updateDto,HttpStatus.CREATED);
		
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<APIResponse> deleteRole(@PathVariable("id") int id) 
	{
		
		service.deleteRole(id);
		
		APIResponse api = new APIResponse();
		api.setMessage("Role Delete");
		api.setSuccess("success");
		
		return new ResponseEntity<>(api,HttpStatus.OK);
		
	}

}

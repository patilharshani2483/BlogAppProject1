package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.BlogCategoryDto;
import com.example.demo.exception.APIResponse;
import com.example.demo.service.BlogCategoryService;

@RestController
@RequestMapping("/blogcategories")
public class BlogCategoryController 
{
	
	@Autowired
	BlogCategoryService blogCategoryService;
	
	@PreAuthorize("hasRole('ADMIN')")
	@PostMapping("")
	public ResponseEntity<BlogCategoryDto> addBlogCategory(@RequestBody BlogCategoryDto dto)
	{
		
		BlogCategoryDto createdDto = blogCategoryService.addBlogCategory(dto);
		
		return new ResponseEntity<>(createdDto,HttpStatus.CREATED);
		
	}
	
	@PreAuthorize("hasAnyRole('ADMIN','USER')")
	@GetMapping("")
	public ResponseEntity<List<BlogCategoryDto>> allBlogcategory() {
		
		List<BlogCategoryDto> allDtos = blogCategoryService.allBlogcategory();
		
		return new ResponseEntity<>(allDtos,HttpStatus.OK);
		
	}
	
	 @PreAuthorize("hasAnyRole('ADMIN','USER')")
	@GetMapping("/{id}")
	public ResponseEntity<BlogCategoryDto> blogCatById(@PathVariable("id") int id) {
		
		BlogCategoryDto dto = blogCategoryService.blogcategoryById(id);
		
		return new ResponseEntity<>(dto,HttpStatus.OK);
		
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@PutMapping("/{id}")
	public ResponseEntity<BlogCategoryDto> update(@RequestBody BlogCategoryDto dto,@PathVariable("id") int id) {
		
		BlogCategoryDto createdDto = blogCategoryService.update(dto, id);
		
		return new ResponseEntity<>(createdDto,HttpStatus.CREATED);
		
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@DeleteMapping("/{id}")
	public ResponseEntity<APIResponse> deleteBlogCategory(@PathVariable("id")int id) {
		
		blogCategoryService.delete(id);
		
		APIResponse api = new APIResponse();
		api.setMessage("BlogCategory Deleted");
		api.setSuccess("success");
		
		return new ResponseEntity<>(api,HttpStatus.OK);
		
	}

}
package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.BlogCategoryDto;

public interface BlogCategoryService 
{
	public List<BlogCategoryDto>  allBlogcategory();
	
	public BlogCategoryDto addBlogCategory(BlogCategoryDto dto);
	
	public BlogCategoryDto blogcategoryById(int id);
	
	public BlogCategoryDto update(BlogCategoryDto dto,int id);
	
	public void delete(int id);
	
	
	
	

}

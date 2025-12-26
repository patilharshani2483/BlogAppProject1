package com.example.demo.serviceImpl;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.BlogCategoryDto;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.model.BlogCategory;
import com.example.demo.repo.BlogCategoryRepo;
import com.example.demo.service.BlogCategoryService;

@Service
public class BlogCategoryServiceImpl implements BlogCategoryService
{
	
	@Autowired
	BlogCategoryRepo blogCategoryRepo;
	
	@Autowired
	ModelMapper mapper;
	

	@Override
	public List<BlogCategoryDto> allBlogcategory()
	{
		// TODO Auto-generated method stub
		
		List<BlogCategory> categories=blogCategoryRepo.findAll();
		List<BlogCategoryDto> categoryDto=categories.stream().map((ele)->mapper.map(ele, BlogCategoryDto.class)).collect(Collectors.toList());
		return categoryDto;
	}

	@Override
	public BlogCategoryDto addBlogCategory(BlogCategoryDto dto) 
	{
		// TODO Auto-generated method stub
		
		BlogCategory blogcat=mapper.map(dto,BlogCategory.class);
		blogCategoryRepo.save(blogcat);
		return mapper.map(blogcat,BlogCategoryDto.class);
	}

	@Override
	public BlogCategoryDto blogcategoryById(int id) 
	{
		// TODO Auto-generated method stub
		
		BlogCategory blogCategory=blogCategoryRepo.findById(id).orElseThrow(()-> new ResourceNotFoundException("BlogCategory", "id", id));
		

		return mapper.map(blogCategory, BlogCategoryDto.class);
	}

	@Override
	public BlogCategoryDto update(BlogCategoryDto dto, int id)
	{
		BlogCategory blogCategory = 
				blogCategoryRepo.findById(id).orElseThrow(()-> new ResourceNotFoundException("BlogCategory", "id", id));
		blogCategory.setName(dto.getName());
		
		BlogCategory updatedBlgcat = blogCategoryRepo.save(blogCategory);
		
		return mapper.map(updatedBlgcat, BlogCategoryDto.class);
		// TODO Auto-generated method stub
		
	}

	@Override
	public void delete(int id) 
	{
		// TODO Auto-generated method stub
		BlogCategory blogCat = 
				blogCategoryRepo.findById(id).orElseThrow(()-> new ResourceNotFoundException("BlogCategory", "id", id));
		
		blogCategoryRepo.deleteById(id);
	}
	

}

package com.example.demo.dto;

public class BlogDto 
{
	
	private int id;
	private String title;
	private String content;
	private String image;
	
	private BlogCategoryDto category;
	
	private UserDto user;
	
	
	
	public BlogCategoryDto getCategory() {
		return category;
	}
	public void setCategory(BlogCategoryDto category) {
		this.category = category;
	}
	public UserDto getUser() {
		return user;
	}
	public void setUser(UserDto user) {
		this.user = user;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getContent() {
		return content;
	}
	public void setContent(String content) {
		this.content = content;
	}
	public String getImage() {
		return image;
	}
	public void setImage(String image) {
		this.image = image;
	}
	
}

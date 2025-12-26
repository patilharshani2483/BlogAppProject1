package com.example.demo.dto;

public class ReviewDto 
{
	int id;
	String title;
	BlogDto blog;
	UserDto User;
	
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
	public BlogDto getBlog() {
		return blog;
	}
	public void setBlog(BlogDto blog) {
		this.blog = blog;
	}
	public UserDto getUser() {
		return User;
	}
	public void setUser(UserDto user) {
		User = user;
	}
	

}

package com.example.demo.model;

import java.util.List;

import jakarta.persistence.*;

@Entity
@Table(name="blog_category")

public class BlogCategory {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	@Column(nullable = false,unique = true,length=150)
    private String name;
	
	@OneToMany(mappedBy = "category",cascade=CascadeType.ALL)
	private List<Blog> blogs;
	
	
	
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

	public List<Blog> getBlogs() {
		return blogs;
	}

	public void setBlogs(List<Blog> blogs) {
		this.blogs = blogs;
	}

	
	

}

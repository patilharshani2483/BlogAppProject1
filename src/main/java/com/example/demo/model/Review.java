package com.example.demo.model;



import jakarta.persistence.*;

@Entity
@Table(name="review")

public class Review
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	@Column(nullable = false,length=255)
	private String title;
	
	@ManyToOne
	@JoinColumn(name="blog_id",nullable=false)
	private Blog blog;
	
	@ManyToOne
	@JoinColumn(name="user_id",nullable=false)
	private User user;
	
	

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

	public Blog getBlog() {
		return blog;
	}

	public void setBlog(Blog blog) {
		this.blog = blog;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	
	
	

}

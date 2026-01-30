package com.capstone.logicoy.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Category {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "category_id")
	private Long id;
	@Column(name = "category_name", nullable = false)
	private String categoryName;
	@Column(name = "catgory_discription")
	private String catgoryDiscription;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getCategoryName() {
		return categoryName;
	}

	public void setCategoryName(String categoryName) {
		this.categoryName = categoryName;
	}

	public String getCatgoryDiscription() {
		return catgoryDiscription;
	}

	public void setCatgoryDiscription(String catgoryDiscription) {
		this.catgoryDiscription = catgoryDiscription;
	}
}

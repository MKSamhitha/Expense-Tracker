package com.expenseTracker.model;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="categories")
public class Category {
	
@Id
@GeneratedValue(strategy=GenerationType.IDENTITY)
private Long categoryId;
private String name;


@OneToMany(mappedBy = "category", cascade = CascadeType.ALL, orphanRemoval = true)
private List<Expense> expenses;


public Category() {
	super();
}



public Category(Long categoryId, String name) {
	super();
	this.categoryId = categoryId;
	this.name = name;
}



public Long getCategoryId() {
	return categoryId;
}



public void setCategoryId(Long categoryId) {
	this.categoryId = categoryId;
}



public String getName() {
	return name;
}



public void setName(String name) {
	this.name = name;
}


public List<Expense> getExpenses() { return expenses; }
public void setExpenses(List<Expense> expenses) { this.expenses = expenses; }

}

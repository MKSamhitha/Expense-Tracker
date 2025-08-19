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
@Table(name="users")
public class User {
	
@Id
@GeneratedValue(strategy=GenerationType.IDENTITY)
private  Long userId;
	
	private String name;
	private String email;
	private String password;
	
	@OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<Expense> expenses;
	
	
	public User() {
		super();
	}
	public User(Long  userId, String name, String email, String password, List<Expense> expense) {
		super();
		this.userId = userId;
		this.name = name;
		this.email = email;
		this.password = password;
		this.expenses = expense;
	}
	public Long  getUserId() {
		return userId;
	}
	public void setUserId(Long  userId) {
		this.userId = userId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public List<Expense> getExpenses() { return expenses; }
    public void setExpenses(List<Expense> expenses) { this.expenses = expenses; }
	
	
}

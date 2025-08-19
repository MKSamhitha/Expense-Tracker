package com.expenseTracker.model;

import java.time.LocalDate;

import org.springframework.boot.autoconfigure.security.SecurityProperties.User;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="expenses")
public class Expense {
	
@Id
@GeneratedValue(strategy=GenerationType.IDENTITY)
private Long  Id;
@ManyToOne
@JoinColumn(name = "user_id", nullable = false)
private User user;

@ManyToOne
@JoinColumn(name = "category_id")
private Category category;
private LocalDate Date;
private String description;

private String payment_type;




public Expense() {
	super();
}




public Expense(Long id, User user, Category category, LocalDate date, String description, String payment_type) {
	super();
	Id = id;
	this.user = user;
	this.category = category;
	Date = date;
	this.description = description;
	this.payment_type = payment_type;
}




public Long getId() {
	return Id;
}




public void setId(Long id) {
	Id = id;
}




public User getUser() {
	return user;
}




public void setUser(User user) {
	this.user = user;
}




public Category getCategory() {
	return category;
}




public void setCategory(Category category) {
	this.category = category;
}




public LocalDate getDate() {
	return Date;
}




public void setDate(LocalDate date) {
	Date = date;
}




public String getDescription() {
	return description;
}




public void setDescription(String description) {
	this.description = description;
}




public String getPayment_type() {
	return payment_type;
}




public void setPayment_type(String payment_type) {
	this.payment_type = payment_type;
}

}
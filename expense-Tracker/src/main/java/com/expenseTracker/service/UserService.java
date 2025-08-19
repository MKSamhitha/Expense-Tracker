package com.expenseTracker.service;

import com.expenseTracker.model.User;

public interface UserService {
	public User saveUser(User newUser);
	public User getUserById(Long id);
	public void deleteUser(Long id);
	public User updateUser(Long id, User updateUser);
}

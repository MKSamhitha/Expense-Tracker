package com.expenseTracker.serciceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.expenseTracker.model.User;
import com.expenseTracker.repository.UserRepository;
import com.expenseTracker.service.UserService;

@Service
public class UserServiceImpl implements UserService {
	
	@Autowired
	private UserRepository repo;
	
	@Override
	public User saveUser(User newUser) {
		return repo.save(newUser);
	}
	
	@Override
	public User getUserById(Long id) {
		return repo.findById(id).orElseThrow();
	}
	
	@Override
	public void deleteUser(Long id) {
		repo.deleteById(id);
	}
	
	@Override
	public User updateUser(Long id, User updateUser) {
		User u= getUserById(id);
		u.setName(updateUser.getName());
		u.setEmail(updateUser.getEmail());
		u.setPassword(updateUser.getPassword());
		u.setExpenses(updateUser.getExpenses());
		
		return repo.save(u);
	}
}

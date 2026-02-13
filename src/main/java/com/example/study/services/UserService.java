package com.example.study.services;



import java.util.List;

import com.example.study.model.User;

public interface UserService {

	public User addUser(User user);
	
	public List<User> getUsers();
	
	public User getUser(int userId);
	
	public User updateUser(User user);
	
	public User deleteUser(int userId);
	
	public User login(String Email);
	
}

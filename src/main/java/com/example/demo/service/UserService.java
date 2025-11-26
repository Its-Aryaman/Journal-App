package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.example.demo.model.User;
import com.example.demo.repo.UserRepo;

@Component
public class UserService {
	
	@Autowired
	private UserRepo repo;
	
	public List<User> getall(){
		return repo.findAll();
	}
	
	public User save(User user) {
		return repo.save(user);
	}
	
	public void delete(String id) {
		repo.deleteById(id);
		return ;
	}
	
	public User findByName(String user) {
		return repo.findByUsername(user);
	}


}

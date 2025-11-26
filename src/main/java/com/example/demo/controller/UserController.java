package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.User;
import com.example.demo.service.UserService;

@RestController()
@RequestMapping("/user")
public class UserController {
	
	
	@Autowired
	private UserService service;
	
	
	@GetMapping
	public ResponseEntity<?> getall(){
		return new ResponseEntity<>(service.getall(),HttpStatus.OK);
	}
	
	@PostMapping()
	public ResponseEntity<?> save(@RequestBody User u){
		return new ResponseEntity<>(service.save(u), HttpStatus.OK);
		
	}
	
	@DeleteMapping("/{id}")
	public Boolean deleteuser(@PathVariable String id) {
		service.delete(id);
		return true;
				
	}
	
	@GetMapping("/{user}")
	public ResponseEntity<User> find(@PathVariable String user){
		User u = service.findByName(user);
		return new ResponseEntity<User>(u, HttpStatus.OK);
	}

}

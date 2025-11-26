package com.example.demo.controller;


import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.RestController;
import com.example.demo.model.JournalEnrty;
import com.example.demo.model.User;
import com.example.demo.service.MyService;
import com.example.demo.service.UserService;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;


@RestController
@RequestMapping("/journal")
public class MyController {

	
	@Autowired
	private MyService service;
	
	@Autowired
	private UserService userService;


	@GetMapping("/{username}")
	public ResponseEntity<?> getAllJournalofUser(@PathVariable String name) {
		User use = userService.findByName(name);
		List<JournalEnrty> all = use.getJounrnalEntires();
		if(!all.isEmpty() && all!= null)
			return new ResponseEntity<>(all, HttpStatus.OK);
		else
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
	}
	
	
	@PostMapping("/{name}")
	public ResponseEntity<JournalEnrty> postMethodName(@RequestBody JournalEnrty entity, @PathVariable String name) {
		try {
			service.save(entity, name);
			return new ResponseEntity<>(entity, HttpStatus.CREATED);
			
		} catch (Exception e) {
			return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
		}
	}
	
	@GetMapping("/id/{id}")
	public ResponseEntity<JournalEnrty> getbyid(@PathVariable String id) {
		
		 Optional<JournalEnrty> entity=service.getById(id);
		 if(entity.isPresent()) {
			 return new ResponseEntity<>(entity.get(),HttpStatus.OK);
		 }
		 return new ResponseEntity<>(HttpStatus.NOT_FOUND);
	}
	

	
	@PutMapping("path/{name}{id}")
	public ResponseEntity<JournalEnrty> putMethodName(@PathVariable String id, @RequestBody JournalEnrty entity, @PathVariable String name) {
		JournalEnrty old = service.getById(id).orElse(null);
		if(old!=null) {
			old.setTitle(entity.getTitle() !=null && !entity.getTitle().equals("")? entity.getTitle() : old.getTitle());
			old.setContent(entity.getContent() !=null && !entity.getContent().equals("")? entity.getContent() : old.getContent());
			service.save1(old);
			return new ResponseEntity<>(old , HttpStatus.OK);
		}
//		Optional<JournalEnrty>  add=  service.update(id, entity);
		return new ResponseEntity<>(HttpStatus.NOT_FOUND);
	} 
	
	@DeleteMapping("path/{name}/{id}")
	public ResponseEntity<String> deleteJournalEntry( @PathVariable String name, @PathVariable String id) {
		service.delete(id,name);
		return new ResponseEntity<>(HttpStatus.PRECONDITION_FAILED);
	}
	
	
}

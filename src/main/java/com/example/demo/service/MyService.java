package com.example.demo.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import javax.management.RuntimeErrorException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.model.JournalEnrty;
import com.example.demo.model.User;
import com.example.demo.repo.JournalEntryRepo;

@Component
public class MyService {
	
	@Autowired
	private JournalEntryRepo repo;
	
	@Autowired
	private UserService userService;
	
	
	public List<JournalEnrty> getAll(){
		return repo.findAll();
	}
	
	@Transactional
	public void save(JournalEnrty e, String name) {
		try {
			
			User user = userService.findByName(name);
//			repo.setDate(LocalDateTime.now());
			JournalEnrty saved = repo.save(e);
			user.getJounrnalEntires().add(saved);
			userService.save(user);
			
		} catch (Exception e2) {
			// TODO: handle exception
			throw new RuntimeException("something went wrong",e2);
		}
	}
	
	public void save1(JournalEnrty e) {
		repo.save(e);
	}
	
	public Optional<JournalEnrty> getById(String id){
		return repo.findById(id);
	}
	
	public JournalEnrty update(String id, JournalEnrty en ) {
		en.setId(id);
        return repo.save(en);
	}
	
	public void delete(String id ,String name) {
		User user = userService.findByName(name);
		user.getJounrnalEntires().removeIf(x -> x.getId().equals(id));
		userService.save(user);
		repo.deleteById(id);
		return ;
	}

}

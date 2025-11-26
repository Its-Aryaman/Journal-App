package com.example.demo.repo;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.demo.model.JournalEnrty;

public interface JournalEntryRepo extends MongoRepository<JournalEnrty, String>{

}

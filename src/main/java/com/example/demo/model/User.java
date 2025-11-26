package com.example.demo.model;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import com.mongodb.lang.NonNull;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Document(collection = "user_Entity")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class User {
	@Id
	private String id;
	@NonNull 
//	@Indexed(unique = true)
	private String username;
	@NonNull
	private String password;
	
	@DBRef
	private List<JournalEnrty> jounrnalEntires = new ArrayList<>();
	
	private List<String> roles;

}

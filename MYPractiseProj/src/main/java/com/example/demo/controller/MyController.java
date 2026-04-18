package com.example.demo.controller;

import java.util.List;
import java.util.Optional;

import javax.management.RuntimeErrorException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.service.annotation.PutExchange;

import com.example.demo.Service.UserService;
import com.example.demo.entities.User;

@RestController
public class MyController {
	@Autowired
	UserService userservice;

	@PostMapping("/myuser")
	public User adduser(@RequestBody User user) {
		return userservice.createuser(user);

	}
	@GetMapping("/myuser")
	public List<User> getuser() {
		return userservice.getAllUser();
		
	}
	
	@GetMapping("/myuser/{id}")
	public ResponseEntity<User> getuserbyId(@PathVariable int id) {
		User user = userservice.findUserbyId(id).orElse(null);
		if(user!= null) {
			return ResponseEntity.ok().body(user);
		}
		else {
			return ResponseEntity.notFound().build();
		}
		
	}
	@PutExchange("/myuser/{id}")
	public ResponseEntity updateuser(@PathVariable int id,@RequestBody User user) {
		User newuser = userservice.updateuser(id,user);
		if(newuser != null) {
			return ResponseEntity.ok().body(newuser);
		}
		return ResponseEntity.notFound().build();
	}
	@DeleteMapping("/myuser/{id}") 
	public ResponseEntity deleteuser(@PathVariable int id) {
		userservice.deleteuser(id);
		return ResponseEntity.ok("user deleted sucessfully");
	}
 }

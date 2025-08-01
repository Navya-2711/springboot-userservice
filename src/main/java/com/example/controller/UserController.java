package com.example.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Service.UserServices;
import com.example.model.User;

@RestController  //returns data in json format
@RequestMapping("/api/user")  //main url

public class UserController {
	
	@Autowired //inject Service class
	UserServices userService;
	
	@PostMapping("/save") //Data Post
	
	//action methods
	
	public ResponseEntity<User> createUser(@RequestBody User user) { 
		// @RequestBody: convert json object to java object(jkson)
		System.out.println("Received: " + user);
		
		User savedUser=userService.createUser(user);
		return ResponseEntity.ok(savedUser);
		
	}
	
	@GetMapping("/getall")
	public List<User> getAllUsers(){
		List<User> users=userService.getAllUsers();
		return users;
	}
	
	@DeleteMapping("/{id}")
	public void deleteUser(@PathVariable Long id) {
		userService.deleteUser(id);
		
	}
	
	@PutMapping("/{id}")
	public User updateUser(@PathVariable Long id,@RequestBody User user) {
	User updatedUser=userService.updateUser(id,user);
	return updatedUser;
	}
		
	

}

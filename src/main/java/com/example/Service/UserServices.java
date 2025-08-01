package com.example.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.model.User;
import com.example.repository.UserRepository;

@Service
public class UserServices {
	
	@Autowired //Inject repository
	
	UserRepository userRepository;

	public User createUser(User user) {
		// TODO Auto-generated method stub
		
		return userRepository.save(user);
		
	}

	public List<User> getAllUsers() {
		// TODO Auto-generated method stub
		return userRepository.findAll();
	}

	public void deleteUser(Long id) {
		// TODO Auto-generated method stub
		userRepository.deleteById(id);
		
	}

	public User updateUser(Long id, User user) {
		//get the data from database based on id
		User existinguser=userRepository.findById(id) 
				.orElseThrow(()-> new RuntimeException("user is not present"));
		existinguser.setName(user.getName());
		existinguser.setEmail(user.getEmail());
		existinguser.setPhoneno(user.getPhoneno());
		
		return existinguser;
	}

}

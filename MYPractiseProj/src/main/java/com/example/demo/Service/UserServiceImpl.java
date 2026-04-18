package com.example.demo.Service;

import java.util.List;
import java.util.Optional;

import javax.management.RuntimeErrorException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Repository.UserRepository;
import com.example.demo.entities.User;
@Service
public class UserServiceImpl implements UserService{
	@Autowired
	UserRepository userrepository;
	@Override
	public User createuser(User user) {
		 return userrepository.save(user);
		
	}
	@Override
	public List<User> getAllUser() {
		// TODO Auto-generated method stub
		return userrepository.findAll();
	}
	@Override
	public Optional<User> findUserbyId(int id) {
		return userrepository.findById(id);
	}
	@Override
	public User updateuser(int id, User user) {
		// TODO Auto-generated method stub
		User newUser = userrepository.findById(id).orElse(null);
		if(newUser != null) {
			return userrepository.save(user);
		}
		else {
		throw new RuntimeException("User not found");
	}
		}
	@Override
	public void deleteuser(int id) {
		userrepository.deleteById(id);
	}

}

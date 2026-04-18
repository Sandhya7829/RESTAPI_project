package com.example.demo.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.demo.entities.User;

public interface UserService {
public User createuser(User user);
public List<User> getAllUser();
public Optional<User> findUserbyId(int id);
public User updateuser(int id, User user);
public void deleteuser(int id);
}

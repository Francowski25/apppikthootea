package com.franco.apppikthootea.service;

import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.franco.apppikthootea.dto.DtoUser;
import com.franco.apppikthootea.entity.User;
import com.franco.apppikthootea.repository.UserRepository;

@Service
public class UserService {
	@Autowired
    private  UserRepository userRepository;

    public User register(DtoUser dtoUser) {

        User user = new User();

        user.setIdUser(UUID.randomUUID().toString());
        user.setName(dtoUser.getName());
        user.setEmail(dtoUser.getEmail());
        user.setPassword(dtoUser.getPassword());
        user.setRole(dtoUser.getRole());
        user.setStatus(dtoUser.getStatus());
        user.setCreatedAt(LocalDateTime.now());

        return userRepository.save(user);
    }

    public User login(String email, String password) {
        return userRepository.findAll()
            .stream()
            .filter(u -> u.getEmail().equals(email) && u.getPassword().equals(password))
            .findFirst()
            .orElse(null);
    }

}

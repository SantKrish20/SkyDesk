package com.skydesk.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.skydesk.repository.UserRepository;
import com.skydesk.model.User;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class AuthController {
    @Autowired
    UserRepository repo;

    @PostMapping("/login")
    public User login(@RequestBody User user){
        return repo.findByUsernameAndPassword(user.getUsername(),user.getPassword());
    }
}
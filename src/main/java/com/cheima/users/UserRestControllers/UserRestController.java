package com.cheima.users.UserRestControllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping; 

import com.cheima.users.entities.User;
import com.cheima.users.service.UserService;

@RestController
@CrossOrigin(origins = "*") 

public class UserRestController {
    @Autowired
    UserService userService;
    @GetMapping("all") 
    public List<User> getAllUsers() { 
        return userService.findAllUsers(); 
    } 


}

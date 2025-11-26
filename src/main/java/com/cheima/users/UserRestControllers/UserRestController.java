package com.cheima.users.UserRestControllers;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.cheima.users.entities.User;
import com.cheima.users.service.UserService;
import com.cheima.users.service.register.RegistrationRequest;

@RestController
@RequestMapping("/users")  // ⬅️ AJOUTEZ
@CrossOrigin(origins = "*")
public class UserRestController {
    
    @Autowired
    UserService userService;

    @GetMapping("/all")  // ⬅️ Corrigé avec le slash
    public List<User> getAllUsers() {
        return userService.findAllUsers();
    }

    // ⬅️ AJOUTEZ CETTE MÉTHODE
    @PostMapping("/register")
    public User register(@RequestBody RegistrationRequest request) {
        return userService.registerUser(request);
    }
}
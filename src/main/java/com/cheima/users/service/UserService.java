package com.cheima.users.service;

import java.util.List;
import com.cheima.users.entities.Role;
import com.cheima.users.entities.User;
import com.cheima.users.service.register.RegistrationRequest;  // ⬅️ AJOUTEZ

public interface UserService {
    User saveUser(User user);
    User findUserByUsername(String username);
    Role addRole(Role role);
    User addRoleToUser(String username, String rolename);
    List<User> findAllUsers();
    User registerUser(RegistrationRequest request);  // ⬅️ AJOUTEZ
}
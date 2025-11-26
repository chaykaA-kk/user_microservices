package com.cheima.users.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.cheima.users.entities.Role;
import com.cheima.users.entities.User;
import com.cheima.users.repos.RoleRepository;
import com.cheima.users.repos.UserRepository;
import com.cheima.users.service.exception.EmailAlreadyExistException;
import com.cheima.users.service.register.RegistrationRequest;

@Transactional
@Service
public class UserServiceImpl implements UserService {
    
    @Autowired
    UserRepository userRep;
    
    @Autowired
    RoleRepository roleRep;
    
    @Autowired
    BCryptPasswordEncoder bCryptPasswordEncoder;
    
    @Override
    public User saveUser(User user) {
        user.setPassword(bCryptPasswordEncoder.encode(user.getPassword()));
        return userRep.save(user);
    }
    
    @Override
    public User addRoleToUser(String username, String rolename) {
        User usr = userRep.findByUsername(username);
        Role r = roleRep.findByRole(rolename);
        usr.getRoles().add(r);
        return usr;
    }
    
    @Override
    public Role addRole(Role role) {
        return roleRep.save(role);
    }
    
    @Override
    public User findUserByUsername(String username) {
        return userRep.findByUsername(username);
    }
    
    @Override
    public List<User> findAllUsers() {
        return userRep.findAll();
    }

    // ⬅️ AJOUTEZ CETTE MÉTHODE
    @Override
    public User registerUser(RegistrationRequest request) {
        // Vérifier si l'email existe déjà
        Optional<User> optionalUser = userRep.findByEmail(request.getEmail());
        if (optionalUser.isPresent()) {
            throw new EmailAlreadyExistException("Email déjà existant!");
        }
        
        // Créer le nouvel utilisateur
        User newUser = new User();
        newUser.setUsername(request.getUsername());
        newUser.setEmail(request.getEmail());
        newUser.setPassword(bCryptPasswordEncoder.encode(request.getPassword()));
        newUser.setEnabled(false);  // Désactivé jusqu'à validation email
        
        userRep.save(newUser);
        
        // Ajouter le rôle USER par défaut
        Role r = roleRep.findByRole("USER");
        List<Role> roles = new ArrayList<>();
        roles.add(r);
        newUser.setRoles(roles);
        
        return userRep.save(newUser);
    }
}
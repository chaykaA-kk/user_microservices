package com.cheima.users.security;

import java.util.ArrayList; 
import java.util.List; 
import org.springframework.beans.factory.annotation.Autowired; 
import org.springframework.security.core.GrantedAuthority; 
import org.springframework.security.core.authority.SimpleGrantedAuthority; 
import org.springframework.security.core.userdetails.UserDetails; 
import org.springframework.security.core.userdetails.UserDetailsService; 
import org.springframework.security.core.userdetails.UsernameNotFoundException; 
import org.springframework.stereotype.Service; 
import com.cheima.users.entities.Role;
import com.cheima.users.entities.User;
import com.cheima.users.service.UserService;


@Service 
public class MyUserDetailsService implements UserDetailsService{
    @Autowired 
    UserService userService;
    @Override 
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException { 
        User user = userService.findUserByUsername(username); 
        if(user == null) { 
            throw new UsernameNotFoundException("User not found in the database"); 
        } 
        List<GrantedAuthority> authorities = new ArrayList<>(); 
         user.getRoles().forEach(role -> { 
            GrantedAuthority auhority = new 
            SimpleGrantedAuthority(role.getRole()); 
            authorities.add(auhority); 
  });
        return new org.springframework.security.core.userdetails.User(user.getUsername(), user.getPassword(), authorities); 
    }

}

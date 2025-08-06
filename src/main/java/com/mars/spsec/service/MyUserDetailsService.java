package com.mars.spsec.service;

import com.mars.spsec.model.MyUserPrincipal;
import com.mars.spsec.model.Users;
import com.mars.spsec.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class MyUserDetailsService  implements UserDetailsService {
    @Autowired
    private UserRepo userRepo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Users user = userRepo.findUsersByUsername(username);
        if(user == null){
            System.out.println("username not found");
            throw new UsernameNotFoundException(username);}
        return new MyUserPrincipal(user);
    }
}

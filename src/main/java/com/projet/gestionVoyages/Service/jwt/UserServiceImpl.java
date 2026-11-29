package com.projet.gestionVoyages.Service.jwt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.projet.gestionVoyages.Repository.UserRepository;
import  com.projet.gestionVoyages.Service.jwt.UserService;

@Service 
public class UserServiceImpl implements UserService{

    private final UserRepository userRepository ;
    
    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override 
    public UserDetailsService userDetailsService(){
        return new UserDetailsService(){
            @Override 
            public UserDetails loadUserByUsername(String username){
                return userRepository.findFirstByEmail(username).orElseThrow(() ->   new UsernameNotFoundException("user not found") );
            }
        };
    }

}

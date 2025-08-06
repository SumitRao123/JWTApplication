package com.example.JWT.Service;

import com.example.JWT.Entity.UserDetailAuth;
import com.example.JWT.Repository.UserAuthRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserAuthService  implements UserDetailsService {

    @Autowired
    UserAuthRepository userAuthRepository;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userAuthRepository.findByUsername(username).orElseThrow();
    }
    public void registerUser(UserDetailAuth userDetailAuth){
        userAuthRepository.save(userDetailAuth);
    }
}

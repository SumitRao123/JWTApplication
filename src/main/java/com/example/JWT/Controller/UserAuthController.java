package com.example.JWT.Controller;

import com.example.JWT.Entity.UserDetailAuth;
import com.example.JWT.Repository.UserAuthRepository;
import com.example.JWT.Service.UserAuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class UserAuthController {

    @Autowired
    UserAuthService userAuthService;

    @Autowired
    PasswordEncoder passwordEncoder;

    @PostMapping("/register")
    public  String registerUser(@RequestBody UserDetailAuth userDetailAuth){

         userDetailAuth.setPassword(passwordEncoder.encode(userDetailAuth.getPassword()));
         userAuthService.registerUser(userDetailAuth);
        return "User Registered user";
    }
    @GetMapping("/users")
    public String getUsersDetails(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        return "fetched user details successfully";
    }

}

package com.example.JWT.Filter;

import com.example.JWT.Util.JWTUtil;
import com.example.JWT.DTO.LoginRequest;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

public class JWTAuthenticationFilter extends OncePerRequestFilter {
    private final  AuthenticationManager authenticationManager;
    private final JWTUtil jwtUtil;

    public  JWTAuthenticationFilter(AuthenticationManager authenticationManager,JWTUtil jwtUtil){
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
    }


    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        if(!request.getServletPath().equals("/generate-token")){
            filterChain.doFilter(request,response);
            return;
        }
        ObjectMapper objectMapper = new ObjectMapper();
        LoginRequest loginRequest = objectMapper.readValue(request.getInputStream(), LoginRequest.class);
        UsernamePasswordAuthenticationToken usernamePasswordAuthenticationToken = new UsernamePasswordAuthenticationToken(loginRequest.getUsername(),loginRequest.getPassword());
        Authentication authentication = authenticationManager.authenticate(usernamePasswordAuthenticationToken);

        if(authentication.isAuthenticated()){
            String token = jwtUtil.generateToken(authentication.getName(),15);//15min Expiry
            response.setHeader("Authorization","Bearer " + token);

            String refreshToken = jwtUtil.generateToken(authentication.getName(),15);
            Cookie cookie = new Cookie("RefreshToken",refreshToken);
            cookie.setHttpOnly(true);//  prevent js to directly accessing the cookie
            cookie.setSecure(true);//  sent over secure https
            cookie.setPath("/refresh-token"); // Cookie will be avaible only for Refresh Endpoints
            cookie.setMaxAge(7*24*60*60); //  7days Expiry time
            response.addCookie(cookie);
        }
    }
}

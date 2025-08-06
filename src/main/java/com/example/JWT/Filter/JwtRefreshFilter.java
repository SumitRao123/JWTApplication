package com.example.JWT.Filter;

import com.example.JWT.Token.JwtAuthenticationToken;
import com.example.JWT.Util.JWTUtil;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.Authentication;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

public class JwtRefreshFilter extends OncePerRequestFilter {

    private final JWTUtil jwtUtil;
    private final AuthenticationManager authenticationManager;

    public JwtRefreshFilter(JWTUtil jwtUtil,AuthenticationManager authenticationManager){
        this.jwtUtil = jwtUtil;
        this.authenticationManager = authenticationManager;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
          if(!request.getServletPath().equals("/refresh-token")){
              filterChain.doFilter(request,response);
              return;
          }
          String token = extractJwtToken(request);
          if(token == null){
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                return;
          }
         JwtAuthenticationToken jwtAuthenticationToken = new JwtAuthenticationToken(token);
         Authentication authentication = authenticationManager.authenticate(jwtAuthenticationToken);
         if(authentication.isAuthenticated()){
             String refreshtoken = jwtUtil.generateToken(authentication.getName(),15);
             response.setHeader("Authorization","Bearer " + refreshtoken);
         }
    }

    public String extractJwtToken(HttpServletRequest request){
        Cookie cookie[] = request.getCookies();
        if(cookie == null){
            return null;
        }
        String refreshToken = null;
        for(Cookie cookie1 : cookie){
            if("RefreshToken".equals(cookie1.getName())){
                refreshToken = cookie1.getValue();
            }
        }
        return refreshToken;
    }
}

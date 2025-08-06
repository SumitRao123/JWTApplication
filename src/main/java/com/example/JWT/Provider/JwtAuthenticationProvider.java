package com.example.JWT.Provider;

import com.example.JWT.Entity.UserDetailAuth;
import com.example.JWT.Token.JwtAuthenticationToken;
import com.example.JWT.Util.JWTUtil;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Component;

@Component
public class JwtAuthenticationProvider implements AuthenticationProvider {

    private final JWTUtil jwtUtil;

    private  final UserDetailsService userDetailsService;

    public  JwtAuthenticationProvider(JWTUtil jwtUtil, UserDetailsService userDetailsService){
         this.jwtUtil = jwtUtil;
         this.userDetailsService = userDetailsService;
    }

    @Override
    public Authentication authenticate(Authentication authentication) throws AuthenticationException {
       String token = ((JwtAuthenticationToken)authentication).getToken();
       if(token  != null){
           String username = jwtUtil.ValidateAndExtractUsername(token);
           UserDetails userDetails = userDetailsService.loadUserByUsername(username);
           return new UsernamePasswordAuthenticationToken(userDetails,null,userDetails.getAuthorities());
       }
       else{
           throw new BadCredentialsException("Invalid Token");
       }
    }

    @Override
    public boolean supports(Class<?> authentication) {
        return JwtAuthenticationToken.class.isAssignableFrom(authentication);
    }
}

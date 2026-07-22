package com.zosh.configuration;

import java.security.Key;
import java.util.List;

import javax.crypto.SecretKey;

import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class JwtValidator extends OncePerRequestFilter {
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response , FilterChain filterChain) throws {
        String jwt = request.getHeader(JwtConstant.JWT_HEADER);
        
        if(jwt !=null){
            jwt = jwt.substring(7);
            
            try {
                SecretKey key = Keys.hmacShaKeyFor(JwtConstant.JWT_SECRET.getBytes());
                Claims claims = Jwts.parser()
                         .verifyWith(Key)
                         .build()
                         .parseSignedClaims(jwt)
                         .getPayload();
                String email = String.valueOf(claims.get("email"));
                String authorities = String.valueOf(claims.get("authorities"));      // Read the authorities (roles/permissions).
        // Example:
        //"ROLE_ADMIN,ROLE_USER"

                List<GrantedAuthority> auths = AuthorityUtils.commaSeparatedStringToAuthorityList(
                    authorities
                );
                Authentication auth = new UsernamePasswordAuthenticationToken(email, null, auths);
                SecurityContextHolder.getContext().setAuthentication(auth);
             

            }
            catch(Exception e){
                throw new BadCredentialsException("Invalid JWT");
            }
        }
        filterChain.doFilter(request, response);
    }

    
}

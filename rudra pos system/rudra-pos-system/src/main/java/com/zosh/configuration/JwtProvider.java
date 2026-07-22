package com.zosh.configuration;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Service;

public class JwtProvider {
    static SecretKey key = Keys.hmacShaKeyFor(JwtConstant.JWT_SECRET.getBytes());


    // after user login generated authicated jwt token

    public String generateToken(Authentication authentication){
        Collection<? extends GrantedAuthority> authorities = authentication.getAuthorities();

        String roles = populateAuthorities(authorities);

        return Jwts.builder()
                .issuedAt(new Date())
                .expiration(new Date(new Date().getTime()+864000))
                .claim("email",authentication.getName())
                .claim("authorities", roles)
                .signWith(key)
                .compact();

    }

    public String getEmailFromToken(String jwt){   ////to get email from jwt token
        jwt = jwt.substring(7);
        Claims claims = Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignesClaims(jwt)
                .getPayload();
        return String.valueOf(claims.get("email"));
    }

}

private String populateAuthorities(
    Collection<? extends GrantedAuthority> authorities){
    set<String> auths = new HashSet<>();
    for(GrantedAuthority authority : authorities){
        auths.add(authority.getAuthority())

    }
    return String.join(",", auths);
    }


package com.cafeteria.backend_cafeteria.config.security;

import com.cafeteria.backend_cafeteria.entity.Usuario;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;


@Service
public class JwtService {

    @Value("${jwt.secret}")
    private String secretKey;

    @Value("${jwt.expiration}")
    private Long expirationTime;

    public String generarToken(Usuario u){
        return Jwts.builder()
                .claim("rol", u.getRol())
                .claim("nombre", u.getNombre())
                .subject(u.getEmail())
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis() + expirationTime))
                .signWith(getSigninKey())
                .compact();
    }

    public String extraerUsername(String token){
        return extraerClaimsToken(token).getSubject();
    }

    public boolean estokenValido(String token, Usuario u){
        final String username = extraerUsername(token);
        return username.equals(u.getEmail()) && !estaExprirado(token);
    }

    private boolean estaExprirado(String token){
        return extraerClaimsToken(token).getExpiration().before(new Date());
    }

    private Claims extraerClaimsToken(String token){
        return Jwts.parser()
                .verifyWith(getSigninKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    public SecretKey getSigninKey(){
        byte[] keyByte = Decoders.BASE64.decode(secretKey);
        return Keys.hmacShaKeyFor(keyByte);
    }

}

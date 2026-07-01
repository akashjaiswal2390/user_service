package com.akash.userservice.security;

import java.security.Key;
import java.util.Date;
import java.util.function.Function;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {

	@Value("${jwt.secret}")
	private String secretKey;

	public String generateToken(String email) {

		return Jwts.builder().subject(email).issuedAt(new Date())
				.expiration(new Date(System.currentTimeMillis() + 1000 * 60 * 30)).signWith((SecretKey) getSignKey())
				.compact();
	}

	private Key getSignKey() {

		return Keys.hmacShaKeyFor(secretKey.getBytes());
	}

	public String extractUsername(String token) {
		 String extractClaims = extractClaims(token, Claims::getSubject);
		 return extractClaims;

	}

	private <T> T extractClaims(String token, Function<Claims, T> resolver) {
      Claims claims = Jwts.parser().verifyWith((SecretKey)getSignKey()).build().parseSignedClaims(token).getPayload();
		
		
		return resolver.apply(claims);
	}

	

}

package com.retailflow.configrations;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

@Service
public class JwtProvider {
	private final SecretKey key;

	public JwtProvider(@Value("${JWT_SECRET}") String secret) {
		this.key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
	}

	public String generateToken(Authentication auth){
		Collection<? extends GrantedAuthority> authorities = auth.getAuthorities();
		String roles = populateAuthorities(authorities);

        return Jwts.builder().issuedAt(new Date())
				.expiration(new Date(new Date().getTime() + 86400000))
				.claim("email",auth.getName())
				.claim("authorities",roles)
				.signWith(key)
				.compact();
	}

	public String getEmailFromJwtToken(String jwt){
		jwt = jwt.substring(7);
		Claims claims = parseClaims(jwt);

		String email = String.valueOf(claims.get("email"));
		return email;
	}

	Claims parseClaims(String token) {
		return Jwts.parser().verifyWith(key).build().parseSignedClaims(token).getPayload();
	}

	private String populateAuthorities(Collection<? extends GrantedAuthority> authorities) {
		Set<String> auths = new HashSet<>();

		for(GrantedAuthority authority : authorities){
			auths.add(authority.getAuthority());
		}
		return String.join(",",auths);
	}
}

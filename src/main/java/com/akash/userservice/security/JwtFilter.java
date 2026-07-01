package com.akash.userservice.security;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.akash.userservice.entity.User;
import com.akash.userservice.repository.BlacklistedTokenRepository;
import com.akash.userservice.repository.UserRepository;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtFilter extends OncePerRequestFilter{
	@Autowired
	private JwtService jwtService;
	
	@Autowired
	private UserRepository repository;
	
	@Autowired
	private BlacklistedTokenRepository blacklistedRepo;
	

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		try {
			String authHeader = request.getHeader("Authorization");
			
			if(authHeader==null|| !authHeader.startsWith("Bearer ")) {
				filterChain.doFilter(request, response);
				return;
			}
			String token=authHeader.substring(7);
			String email = jwtService.extractUsername(token);
			if (blacklistedRepo.existsByToken(token)) {
			    response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
			    response.getWriter().write("Token has been logged out");
			    return;
			}
			
			User user = repository.findByEmail(email).orElseThrow(()->new RuntimeException("User not found"));
			
	         List<SimpleGrantedAuthority> authorities = List.of(new SimpleGrantedAuthority("ROLE_"+user.getRole()));
			
	           
			UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
					user,
					null,
					authorities);
			SecurityContextHolder.getContext().setAuthentication(authToken);
			
		} catch (Exception e) {

		response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
		response.getWriter().write("Invalid or Expired");
		return;
		}
		
		
		
		filterChain.doFilter(request, response);
	}

}

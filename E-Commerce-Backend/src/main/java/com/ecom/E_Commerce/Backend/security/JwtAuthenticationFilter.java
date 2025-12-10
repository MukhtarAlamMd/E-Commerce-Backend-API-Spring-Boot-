package com.ecom.E_Commerce.Backend.security;

import com.ecom.E_Commerce.Backend.util.JwtUtils;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import java.io.IOException;
import java.util.Collections;

public class JwtAuthenticationFilter extends OncePerRequestFilter {

  private final JwtUtils jwtUtils;
  public JwtAuthenticationFilter(JwtUtils jwtUtils, CustomUserDetailsService userDetailsService) { this.jwtUtils = jwtUtils; }

  @Override
  protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
      throws ServletException, IOException {

    String header = request.getHeader("Authorization");
    String token = null;
    if (StringUtils.hasText(header) && header.startsWith("Bearer ")) token = header.substring(7);

    if (token != null && jwtUtils.validateToken(token)) {
      String username = jwtUtils.getUsernameFromToken(token);
      String role = jwtUtils.getRoleFromToken(token);
      UsernamePasswordAuthenticationToken auth = new UsernamePasswordAuthenticationToken(
        username, null, Collections.singletonList(new SimpleGrantedAuthority(role))
      );
      SecurityContextHolder.getContext().setAuthentication(auth);
    }
    chain.doFilter(request, response);
  }
}

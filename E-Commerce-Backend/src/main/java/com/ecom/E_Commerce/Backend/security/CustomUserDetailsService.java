package com.ecom.E_Commerce.Backend.security;
import com.ecom.E_Commerce.Backend.entity.User;
import com.ecom.E_Commerce.Backend.repository.UserRepository;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;
@Service
public class CustomUserDetailsService implements UserDetailsService {
  private final UserRepository userRepository;
  public CustomUserDetailsService(UserRepository userRepository) { this.userRepository = userRepository; }

  @Override
  public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
    User u = userRepository.findByUsername(username)
             .orElseThrow();
    return org.springframework.security.core.userdetails.User
        .withUsername(u.getUsername())
        .password(u.getPassword())
        .roles(u.getRole().replace("ROLE_", "")) // ensure role stored like ROLE_USER
        .build();
  }
}

package com.sam.spring.security.service;


import com.sam.spring.security.dto.AuthRequest;
import com.sam.spring.security.dto.AuthResponse;
import com.sam.spring.security.entity.Role;
import com.sam.spring.security.entity.User;
import com.sam.spring.security.jwt.JwtUtils;
import com.sam.spring.security.repository.RoleRepository;
import com.sam.spring.security.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;

import static com.sam.spring.security.constant.AppConstant.ROLE_USER;

@Service
@AllArgsConstructor
public class UserService {
  private final UserRepository userRepository;
  private final RoleRepository roleRepository;
  private final PasswordEncoder passwordEncoder;
  private final AuthenticationManager authenticationManager;
  private final JwtUtils jwtUtils;


  public User register(String username, String email, String password) {
    if (userRepository.existsByUsername(username)) {
      throw new IllegalArgumentException("Username already taken");
    }

    if (userRepository.existsByEmail(email)) {
          throw new IllegalArgumentException("Email already taken");
    }

    Role userRole = roleRepository.findByName(ROLE_USER)
                      .orElseGet(() -> roleRepository.save(new Role(null, ROLE_USER)));
    User user = new User();
    user.setUsername(username);
    user.setEmail(email);
    user.setPassword(passwordEncoder.encode(password));
    user.setRoles(Set.of(userRole));
    return userRepository.save(user);
  }

  public AuthResponse login(AuthRequest request) {
      var authToken = new UsernamePasswordAuthenticationToken(request.username(), request.password());
      Authentication auth = authenticationManager.authenticate(authToken);
      UserDetails userDetails = (UserDetails) auth.getPrincipal();
      String token = jwtUtils.generateTokenFromUsername(userDetails);
      return new AuthResponse(token);
  }
}
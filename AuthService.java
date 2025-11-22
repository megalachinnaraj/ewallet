// src/main/java/com/example/wallet/auth/AuthService.java
package com.example.wallet.auth;

import com.example.wallet.auth.dto.AuthResponse;
import com.example.wallet.auth.dto.LoginRequest;
import com.example.wallet.customer.Customer;
import com.example.wallet.customer.CustomerRepository;
import com.example.wallet.security.JwtService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class AuthService {

  private final CustomerRepository repo;
  private final BCryptPasswordEncoder encoder;
  private final JwtService jwtService;

  public AuthService(CustomerRepository repo, BCryptPasswordEncoder encoder, JwtService jwtService) {
    this.repo = repo;
    this.encoder = encoder;
    this.jwtService = jwtService;
  }

  public AuthResponse login(LoginRequest req) {
    Customer c = repo.findByMobileNo(req.getMobileNo())
        .orElseThrow(() -> new IllegalArgumentException("Invalid credentials"));

    if (!c.isEnabled() || !encoder.matches(req.getPassword(), c.getPasswordHash())) {
      throw new IllegalArgumentException("Invalid credentials");
    }

    Long walletId = c.getWallet().getId();
    String token = jwtService.generateToken(
        c.getMobileNo(),
        Map.of("uid", c.getId(), "walletId", walletId)
    );

    return new AuthResponse(c.getId(), walletId, token, jwtService.getExpirationSeconds());
  }
}

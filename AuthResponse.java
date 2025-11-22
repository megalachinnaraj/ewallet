// src/main/java/com/example/wallet/auth/dto/AuthResponse.java
package com.example.wallet.auth.dto;

public class AuthResponse {
  private Long userId;
  private Long walletId;
  private String accessToken;
  private String tokenType = "Bearer";
  private long expiresInSeconds;

  public AuthResponse(Long userId, Long walletId, String accessToken, long expiresInSeconds) {
    this.userId = userId;
    this.walletId = walletId;
    this.accessToken = accessToken;
    this.expiresInSeconds = expiresInSeconds;
  }

  public Long getUserId() { return userId; }
  public Long getWalletId() { return walletId; }
  public String getAccessToken() { return accessToken; }
  public String getTokenType() { return tokenType; }
  public long getExpiresInSeconds() { return expiresInSeconds; }
}

// src/main/java/com/example/wallet/auth/dto/LoginRequest.java
package com.example.wallet.auth.dto;

import jakarta.validation.constraints.NotBlank;

public class LoginRequest {
  @NotBlank
  private String mobileNo;

  @NotBlank
  private String password;

  public String getMobileNo() { return mobileNo; }
  public void setMobileNo(String mobileNo) { this.mobileNo = mobileNo; }
  public String getPassword() { return password; }
  public void setPassword(String password) { this.password = password; }
}

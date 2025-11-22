// src/main/java/com/example/wallet/wallet/dto/WalletBalanceResponse.java
package com.example.wallet.wallet.dto;

public class WalletBalanceResponse {
  private Long walletId;
  private String currency;

  public WalletBalanceResponse(Long walletId, String currency) {
    this.walletId = walletId;
    this.currency = currency;
  }

  public Long getWalletId() { return walletId; }
  public String getCurrency() { return currency; }
}

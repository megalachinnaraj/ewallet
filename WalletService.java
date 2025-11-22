// src/main/java/com/example/wallet/wallet/WalletService.java
package com.example.wallet.wallet;

import com.example.wallet.customer.Wallet;
import com.example.wallet.customer.WalletRepository;
import com.example.wallet.wallet.dto.WalletBalanceResponse;
import org.springframework.stereotype.Service;

@Service
public class WalletService {

  private final WalletRepository repo;

  public WalletService(WalletRepository repo) {
    this.repo = repo;
  }

  public WalletBalanceResponse getBalance(Long walletId) {
    Wallet w = repo.findById(walletId)
        .orElseThrow(() -> new IllegalArgumentException("Wallet not found"));
    // Per spec: return walletId and currency
    return new WalletBalanceResponse(w.getId(), w.getCurrency());
  }
}

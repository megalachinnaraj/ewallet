// src/main/java/com/example/wallet/wallet/WalletController.java
package com.example.wallet.wallet;

import com.example.wallet.wallet.dto.WalletBalanceResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/wallet")
public class WalletController {

  private final WalletService walletService;

  public WalletController(WalletService walletService) {
    this.walletService = walletService;
  }

  @GetMapping("/{walletId}/balance")
  public ResponseEntity<?> getBalance(@PathVariable Long walletId) {
    try {
      WalletBalanceResponse response = walletService.getBalance(walletId);
      return ResponseEntity.ok(response);
    } catch (IllegalArgumentException ex) {
      return ResponseEntity.status(404).body(java.util.Map.of("error", ex.getMessage()));
    }
  }
}

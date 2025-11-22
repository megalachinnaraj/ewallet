// src/main/java/com/example/wallet/customer/WalletRepository.java
package com.example.wallet.customer;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface WalletRepository extends JpaRepository<Wallet, Long> {
  Optional<Wallet> findById(Long id);
}

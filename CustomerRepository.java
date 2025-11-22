// src/main/java/com/example/wallet/customer/CustomerRepository.java
package com.example.wallet.customer;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
  Optional<Customer> findByMobileNo(String mobileNo);
}

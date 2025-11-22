// src/main/java/com/example/wallet/config/DataBootstrap.java
package com.example.wallet.config;

import com.example.wallet.customer.Customer;
import com.example.wallet.customer.CustomerRepository;
import com.example.wallet.customer.Wallet;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;

import java.math.BigDecimal;

@Configuration
public class DataBootstrap {

  @Bean
  CommandLineRunner init(CustomerRepository customers, BCryptPasswordEncoder encoder) {
    return args -> {
      if (customers.findByMobileNo("9876543210").isEmpty()) {
        Customer c = new Customer();
        c.setFullName("Test User");
        c.setMobileNo("9876543210");
        c.setPasswordHash(encoder.encode("StrongPass123!"));
        c.setEnabled(true);

        Wallet w = new Wallet();
        w.setCurrency("INR");
        w.setBalance(new BigDecimal("500.00"));
        w.setCustomer(c);

        c.setWallet(w);
        customers.save(c);
      }
    };
  }
}

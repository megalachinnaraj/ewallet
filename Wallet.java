// src/main/java/com/example/wallet/customer/Wallet.java
package com.example.wallet.customer;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "wallets")
public class Wallet {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(name = "balance", nullable = false)
  private BigDecimal balance = BigDecimal.ZERO;

  @Column(name = "currency", nullable = false, length = 3)
  private String currency = "INR";

  @OneToOne
  @JoinColumn(name = "customer_id", nullable = false, foreignKey = @ForeignKey(name = "fk_wallet_customer"))
  private Customer customer;

  // getters and setters
  public Long getId() { return id; }
  public BigDecimal getBalance() { return balance; }
  public void setBalance(BigDecimal balance) { this.balance = balance; }
  public String getCurrency() { return currency; }
  public void setCurrency(String currency) { this.currency = currency; }
  public Customer getCustomer() { return customer; }
  public void setCustomer(Customer customer) { this.customer = customer; }
}

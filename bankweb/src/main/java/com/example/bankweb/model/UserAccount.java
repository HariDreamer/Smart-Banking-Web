package com.example.bankweb.model;

import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;

@Entity
public class UserAccount {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(unique = true)
  private String accountNumber;

  private String accountType;
  private Double balance = 0.0;
  
  @ManyToOne
  @JoinColumn(name = "user_id")
  @JsonIgnore
  private User user;


  @PrePersist
  public void generateAccountNumber() {
    this.accountNumber = "SB" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
  }

public Long getId() {
	return id;
}

public void setId(Long id) {
	this.id = id;
}

public String getAccountNumber() {
	return accountNumber;
}

public void setAccountNumber(String accountNumber) {
	this.accountNumber = accountNumber;
}

public Double getBalance() {
	return balance;
}

public String getAccountType() {
	return accountType;
}

public void setAccountType(String accountType) {
	this.accountType = accountType;
}

public void setBalance(Double balance) {
	this.balance = balance;
}

public User getUser() {
	return user;
}

public void setUser(User user) {
	this.user = user;
}


  // Getters and setters
  
}
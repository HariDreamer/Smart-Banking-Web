package com.example.bankweb.model;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Transaction {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String fromAccountNumber;
  private String fromAccountHolder;
  private String toAccountNumber;
  private String toAccountHolder;
  private Double amount;
  private String type;
  private LocalDateTime timestamp = LocalDateTime.now();
public Long getId() {
	return id;
}
public void setId(Long id) {
	this.id = id;
}
public String getFromAccountNumber() {
	return fromAccountNumber;
}
public void setFromAccountNumber(String fromAccountNumber) {
	this.fromAccountNumber = fromAccountNumber;
}
public String getFromAccountHolder() {
	return fromAccountHolder;
}
public void setFromAccountHolder(String fromAccountHolder) {
	this.fromAccountHolder = fromAccountHolder;
}
public String getToAccountNumber() {
	return toAccountNumber;
}
public void setToAccountNumber(String toAccountNumber) {
	this.toAccountNumber = toAccountNumber;
}
public String getToAccountHolder() {
	return toAccountHolder;
}
public void setToAccountHolder(String toAccountHolder) {
	this.toAccountHolder = toAccountHolder;
}
public Double getAmount() {
	return amount;
}
public void setAmount(Double amount) {
	this.amount = amount;
}
public String getType() {
	return type;
}
public void setType(String type) {
	this.type = type;
}
public LocalDateTime getTimestamp() {
	return timestamp;
}
public void setTimestamp(LocalDateTime timestamp) {
	this.timestamp = timestamp;
}
public Transaction(Long id, String fromAccountNumber, String fromAccountHolder, String toAccountNumber,
		String toAccountHolder, Double amount, String type, LocalDateTime timestamp) {
	super();
	this.id = id;
	this.fromAccountNumber = fromAccountNumber;
	this.fromAccountHolder = fromAccountHolder;
	this.toAccountNumber = toAccountNumber;
	this.toAccountHolder = toAccountHolder;
	this.amount = amount;
	this.type = type;
	this.timestamp = timestamp;
}

public Transaction() {
	
}

  // Getters and setters

  
  
}

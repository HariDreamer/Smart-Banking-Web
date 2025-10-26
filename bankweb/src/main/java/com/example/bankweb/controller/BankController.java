package com.example.bankweb.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.bankweb.model.Transaction;
import com.example.bankweb.model.User;
import com.example.bankweb.model.UserAccount;
import com.example.bankweb.service.BankService;

@RestController
@CrossOrigin(origins = "http://127.0.0.1:5500")
@RequestMapping("/api")
public class BankController {
  @Autowired private BankService service;

  @PostMapping("/register")
  public User register(@RequestParam String username, @RequestParam String password) {
    return service.register(username, password);
  }

  @PostMapping("/login")
  public User login(@RequestParam String username, @RequestParam String password) {
    return service.login(username, password);
  }

  @PostMapping("/account")
  public UserAccount createAccount(@RequestParam String username, @RequestParam String accountType) {
    return service.createAccount(username, accountType);
  }


  @PostMapping("/deposit")
  public UserAccount deposit(@RequestParam String accountNumber, @RequestParam Double amount) {
    return service.deposit(accountNumber, amount);
  }

  @PostMapping("/withdraw")
  public UserAccount withdraw(@RequestParam String accountNumber, @RequestParam Double amount) {
    return service.withdraw(accountNumber, amount);
  }

  @PostMapping("/transfer")
  public String transfer(@RequestParam String from, @RequestParam String to, @RequestParam Double amount) {
    service.transfer(from, to, amount);
    return "Transfer successful";
  }

  @GetMapping("/transactions")
  public List<Transaction> transactions() {
    return service.getTransactions();
  }

  @GetMapping("/balance")
  public Double totalBalance(@RequestParam String username) {
    return service.getTotalBalance(username);
  }

  @GetMapping("/accounts")
  public List<UserAccount> userAccounts(@RequestParam String username) {
    return service.getUserAccounts(username);
  }
}

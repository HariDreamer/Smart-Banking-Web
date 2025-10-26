package com.example.bankweb.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.bankweb.model.UserAccount;
import com.example.bankweb.model.Transaction;
import com.example.bankweb.model.User;
import com.example.bankweb.repository.TransactionRepository;
import com.example.bankweb.repository.UserAccountRepository;
import com.example.bankweb.repository.UserRepository;

@Service
public class BankService {
  @Autowired private UserRepository userRepo;
  @Autowired private UserAccountRepository accountRepo;
  @Autowired private TransactionRepository txnRepo;

  public User register(String username, String password) {
    if (userRepo.findByUsername(username).isPresent()) throw new RuntimeException("User exists");
    User user = new User();
    user.setUsername(username);
    user.setPassword(password);
    return userRepo.save(user);
  }

  public User login(String username, String password) {
    return userRepo.findByUsername(username)
      .filter(u -> u.getPassword().equals(password))
      .orElseThrow(() -> new RuntimeException("Invalid credentials"));
  }

  public UserAccount createAccount(String username,String accountType) {
    User user = userRepo.findByUsername(username).orElseThrow();
    UserAccount acc = new UserAccount();
    acc.setUser(user);
    acc.setAccountType(accountType);
    return accountRepo.save(acc);
  }

  public UserAccount deposit(String accountNumber, Double amount) {
    UserAccount acc = accountRepo.findByAccountNumber(accountNumber).orElseThrow();
    acc.setBalance(acc.getBalance() + amount);
    accountRepo.save(acc);
    txnRepo.save(new Transaction(null, accountNumber, acc.getUser().getUsername(), null, null, amount, "DEPOSIT", LocalDateTime.now()));
    return acc;
  }

  public UserAccount withdraw(String accountNumber, Double amount) {
    UserAccount acc = accountRepo.findByAccountNumber(accountNumber).orElseThrow();
    if (acc.getBalance() < amount) throw new RuntimeException("Insufficient funds");
    acc.setBalance(acc.getBalance() - amount);
    accountRepo.save(acc);
    txnRepo.save(new Transaction(null, accountNumber, acc.getUser().getUsername(), null, null, amount, "WITHDRAW", LocalDateTime.now()));
    return acc;
  }

  public void transfer(String fromAccNum, String toAccNum, Double amount) {
    UserAccount from = accountRepo.findByAccountNumber(fromAccNum).orElseThrow();
    UserAccount to = accountRepo.findByAccountNumber(toAccNum).orElseThrow();
    if (from.getBalance() < amount) throw new RuntimeException("Insufficient funds");
    from.setBalance(from.getBalance() - amount);
    to.setBalance(to.getBalance() + amount);
    accountRepo.save(from);
    accountRepo.save(to);
    txnRepo.save(new Transaction(null, fromAccNum, from.getUser().getUsername(), toAccNum, to.getUser().getUsername(), amount, "TRANSFER", LocalDateTime.now()));
  }

  public List<Transaction> getTransactions() {
    return txnRepo.findAll();
  }

  public Double getTotalBalance(String username) {
    User user = userRepo.findByUsername(username).orElseThrow();
    return accountRepo.findByUser(user).stream().mapToDouble(UserAccount::getBalance).sum();
  }

  public List<UserAccount> getUserAccounts(String username) {
    User user = userRepo.findByUsername(username).orElseThrow();
    return accountRepo.findByUser(user);
  }
}
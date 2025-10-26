package com.example.bankweb.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.bankweb.model.User;
import com.example.bankweb.model.UserAccount;

public interface UserAccountRepository extends JpaRepository<UserAccount, Long> {
	  Optional<UserAccount> findByAccountNumber(String accountNumber);
	  List<UserAccount> findByUser(User user);
	}


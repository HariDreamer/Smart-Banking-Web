package com.example.bankweb.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.bankweb.model.Transaction;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
	
}

package com.said.simplified_transaction_system.infrastructure.repositories;

import com.said.simplified_transaction_system.infrastructure.entities.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
}

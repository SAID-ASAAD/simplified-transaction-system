package com.said.simplified_transaction_system.infrastructure.repositories;

import com.said.simplified_transaction_system.infrastructure.entities.Wallet;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WalletRepository extends JpaRepository<Wallet, Long> {
}

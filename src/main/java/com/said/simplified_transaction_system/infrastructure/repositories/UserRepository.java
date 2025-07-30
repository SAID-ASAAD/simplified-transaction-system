package com.said.simplified_transaction_system.infrastructure.repositories;

import com.said.simplified_transaction_system.infrastructure.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}

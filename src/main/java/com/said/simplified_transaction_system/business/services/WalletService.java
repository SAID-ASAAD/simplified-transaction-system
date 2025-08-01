package com.said.simplified_transaction_system.business.services;

import com.said.simplified_transaction_system.business.exceptions.ResourceNotFoundException;
import com.said.simplified_transaction_system.infrastructure.entities.User;
import com.said.simplified_transaction_system.infrastructure.entities.Wallet;
import com.said.simplified_transaction_system.infrastructure.repositories.UserRepository;
import com.said.simplified_transaction_system.infrastructure.repositories.WalletRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class WalletService {

    private final WalletRepository walletRepository;
    private final UserRepository userRepository;


     void createWallet(Wallet walletEntity) {
        walletRepository.save(walletEntity);
    }

    public List<Wallet> getAllWallets() {
         return walletRepository.findAll();
    }

    public Wallet getWalletByUserId(Long userId) {
         User userEntity = userRepository.findById(userId).orElseThrow(() ->  new ResourceNotFoundException(userId));
         return userEntity.getWallet();
    }
}

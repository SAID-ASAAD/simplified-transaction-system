package com.said.simplified_transaction_system.controller;

import com.said.simplified_transaction_system.business.services.WalletService;
import com.said.simplified_transaction_system.infrastructure.entities.Wallet;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/wallets")
@RequiredArgsConstructor
public class WalletController {

    private final WalletService walletService;

    @GetMapping
    public ResponseEntity<List<Wallet>> getAllWallets() {
        return ResponseEntity.ok().body(walletService.getAllWallets());
    }

    @GetMapping(value = "{userId}")
    public ResponseEntity<Wallet> getWalletByUserId(@PathVariable Long userId) {
        return ResponseEntity.ok().body(walletService.getWalletByUserId(userId));
    }
}

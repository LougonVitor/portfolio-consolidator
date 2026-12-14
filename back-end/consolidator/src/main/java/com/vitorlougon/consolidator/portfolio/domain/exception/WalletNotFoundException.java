package com.vitorlougon.consolidator.portfolio.domain.exception;

public class WalletNotFoundException extends RuntimeException {
    public WalletNotFoundException(Long walletId) {
        super("Wallet " + walletId + " not found.");
    }
}
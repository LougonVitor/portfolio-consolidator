package com.vitorlougon.consolidator.portfolio.application.dto;

import com.vitorlougon.consolidator.portfolio.domain.model.Wallet;

public record WalletCommand(String bank, String name) {
    public static WalletCommand from(Wallet wallet) {
        return new WalletCommand(wallet.getBank(), wallet.getName());
    }
}
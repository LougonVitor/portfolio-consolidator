package com.vitorlougon.consolidator.portfolio.application.dto;

import com.vitorlougon.consolidator.portfolio.domain.model.Wallet;

public record WalletApplicationResponse(String bank, String name) {
    public static WalletApplicationResponse from(Wallet wallet) {
        return new WalletApplicationResponse(wallet.getBank(), wallet.getName());
    }
}
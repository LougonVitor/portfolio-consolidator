package com.vitorlougon.consolidator.portfolio.application.dto;

import com.vitorlougon.consolidator.portfolio.domain.model.Wallet;

public record WalletApplicationResponse(Long id, String bank, String name) {
    public static WalletApplicationResponse from(Wallet wallet) {
        return new WalletApplicationResponse(wallet.getId(), wallet.getBank(), wallet.getName());
    }
}
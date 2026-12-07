package com.vitorlougon.consolidator.portfolio.application.mapper;

import com.vitorlougon.consolidator.portfolio.application.dto.WalletApplicationResponse;
import com.vitorlougon.consolidator.portfolio.application.dto.WalletCommand;
import com.vitorlougon.consolidator.portfolio.domain.model.Wallet;

public class WalletApplicationMapper {
    public static WalletApplicationResponse toResponse(Wallet wallet) {
        return new WalletApplicationResponse(
                wallet.getId(),
                wallet.getBank(),
                wallet.getName()
        );
    }

    public static Wallet toDomain(WalletCommand command) {
        return new Wallet(
            command.bank(),
            command.name()
        );
    }
}
package com.vitorlougon.consolidator.portfolio.infrastructure.mapper;

import java.util.Optional;

import com.vitorlougon.consolidator.portfolio.domain.model.Wallet;
import com.vitorlougon.consolidator.portfolio.infrastructure.entity.WalletEntity;

public class WalletInfraMapper {
    public static Wallet toDomain(WalletEntity entity) {
        return new Wallet(
                entity.getId(),
                entity.getBank(),
                entity.getName()
        );
    }

    public static Optional<Wallet> toOptionalDomain(Optional<WalletEntity> entity) {
        Optional<Wallet> wallet = Optional.ofNullable(new Wallet(entity.get().getId(), entity.get().getName(), entity.get().getBank()));

        return wallet;
    }

    public static WalletEntity toEntity(Wallet wallet) {
        return new WalletEntity(
                wallet.getId(),
                wallet.getBank(),
                wallet.getName()
        );
    }
}
package com.vitorlougon.consolidator.portfolio.domain.repository;

import java.util.List;
import java.util.Optional;

import com.vitorlougon.consolidator.portfolio.domain.model.Wallet;

public interface WalletRepository {
    List<Wallet> listAll();
    Optional<Wallet> findById(Long id);
    Optional<Wallet> create(Wallet wallet);
    Optional<Wallet> update(Wallet wallet);
    void delete(Long id);
    boolean existsById(Long id);
}
package com.vitorlougon.consolidator.portfolio.infrastructure.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.vitorlougon.consolidator.portfolio.domain.model.Wallet;
import com.vitorlougon.consolidator.portfolio.domain.repository.WalletRepository;
import com.vitorlougon.consolidator.portfolio.infrastructure.entity.WalletEntity;
import com.vitorlougon.consolidator.portfolio.infrastructure.mapper.WalletInfraMapper;

@Repository
public class WalletRepositoryAdapter implements WalletRepository {
    private final WalletJpaRepository walletJpaRepository;

    public WalletRepositoryAdapter(WalletJpaRepository jpaRepository) {
        this.walletJpaRepository = jpaRepository;
    }

    @Override
    public List<Wallet> listAll() {
        return this.walletJpaRepository.findAll().stream().map(WalletInfraMapper::toDomain).toList();
    }

    @Override 
    public Optional<Wallet> findById(Long id) {
        Optional<Wallet> wallet = this.walletJpaRepository.findById(id).map(WalletInfraMapper::toDomain);

        return wallet;
    }

    @Override
    public Optional<Wallet> create(Wallet wallet) {
        WalletEntity entity = this.walletJpaRepository.save(WalletInfraMapper.toEntity(wallet));

        return Optional.ofNullable(WalletInfraMapper.toDomain(entity));
    }

    @Override
    public Optional<Wallet> update(Wallet wallet) {
        WalletEntity response = this.walletJpaRepository.save(WalletInfraMapper.toEntity(wallet));

        return Optional.ofNullable(WalletInfraMapper.toDomain(response));
    }

    @Override
    public void delete(Long id) {
        this.walletJpaRepository.deleteById(id);
    }

    @Override
    public boolean existsById(Long id) {
        return this.walletJpaRepository.existsById(id);
    }
}
package com.vitorlougon.consolidator.portfolio.infrastructure.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vitorlougon.consolidator.portfolio.infrastructure.entity.WalletEntity;

public interface WalletJpaRepository extends JpaRepository<WalletEntity, Long> {
    @Override 
    boolean existsById(Long id);
}
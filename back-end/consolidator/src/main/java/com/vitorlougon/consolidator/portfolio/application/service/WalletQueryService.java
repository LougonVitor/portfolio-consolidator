package com.vitorlougon.consolidator.portfolio.application.service;

import java.util.List;

import com.vitorlougon.consolidator.portfolio.domain.exception.WalletNotFoundException;
import org.springframework.stereotype.Service;

import com.vitorlougon.consolidator.portfolio.application.dto.WalletApplicationResponse;
import com.vitorlougon.consolidator.portfolio.application.mapper.WalletApplicationMapper;
import com.vitorlougon.consolidator.portfolio.domain.model.Wallet;
import com.vitorlougon.consolidator.portfolio.domain.repository.WalletRepository;

@Service
public class WalletQueryService {
    private final WalletRepository walletRepository;

    public WalletQueryService(WalletRepository repository) {
        this.walletRepository = repository;
    }

    public List<WalletApplicationResponse> listAll() {
        return walletRepository.listAll().stream().map(WalletApplicationMapper::toResponse).toList();
    }

    public WalletApplicationResponse findById(Long id) {
        Wallet wallet = this.walletRepository.findById(id).orElseThrow(
            () -> new WalletNotFoundException(id)
        );

        return WalletApplicationResponse.from(wallet);
    }
}
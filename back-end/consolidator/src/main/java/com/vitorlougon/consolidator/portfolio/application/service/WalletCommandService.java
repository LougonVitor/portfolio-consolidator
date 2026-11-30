package com.vitorlougon.consolidator.portfolio.application.service;

import org.springframework.stereotype.Service;

import com.vitorlougon.consolidator.portfolio.application.dto.WalletApplicationResponse;
import com.vitorlougon.consolidator.portfolio.application.dto.WalletCommand;
import com.vitorlougon.consolidator.portfolio.application.mapper.WalletApplicationMapper;
import com.vitorlougon.consolidator.portfolio.domain.repository.WalletRepository;

@Service 
public class WalletCommandService {
    private final WalletRepository walletRepository;

    public WalletCommandService(WalletRepository repository) {
        this.walletRepository = repository;
    }

    public WalletApplicationResponse create(WalletCommand command) {
        WalletApplicationResponse response = WalletApplicationResponse.from(
            this.walletRepository.create(WalletApplicationMapper.toDomain(command))
                .orElseThrow(
                    () -> new RuntimeException("")
                )
        );
        return response;
    }
}
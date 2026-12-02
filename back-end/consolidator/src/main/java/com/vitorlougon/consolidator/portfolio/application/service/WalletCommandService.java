package com.vitorlougon.consolidator.portfolio.application.service;

import org.springframework.stereotype.Service;

import com.vitorlougon.consolidator.portfolio.application.dto.WalletApplicationResponse;
import com.vitorlougon.consolidator.portfolio.application.dto.WalletCommand;
import com.vitorlougon.consolidator.portfolio.application.mapper.WalletApplicationMapper;
import com.vitorlougon.consolidator.portfolio.domain.repository.WalletRepository;

@Service 
public class WalletCommandService {
    private final WalletRepository walletRepository;

    public WalletCommandService(WalletRepository repository, WalletQueryService queryService) {
        this.walletRepository = repository;
    }

    private WalletApplicationResponse getWalletOrThrow(Long id) {
        return WalletApplicationResponse.from(this.walletRepository.findById(id).orElseThrow(
            () -> new RuntimeException("Wallet not found")
        ));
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

    public void delete(Long id) {
        if(!this.walletRepository.existsById(id)) {
            throw new RuntimeException("Wallet does not exist!");
        }

        this.walletRepository.delete(id);
    }
}
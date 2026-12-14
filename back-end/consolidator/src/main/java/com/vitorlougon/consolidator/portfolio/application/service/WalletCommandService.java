package com.vitorlougon.consolidator.portfolio.application.service;

import com.vitorlougon.consolidator.portfolio.domain.exception.WalletNotFoundException;
import org.springframework.stereotype.Service;

import com.vitorlougon.consolidator.portfolio.application.dto.WalletApplicationResponse;
import com.vitorlougon.consolidator.portfolio.application.dto.WalletCommand;
import com.vitorlougon.consolidator.portfolio.application.mapper.WalletApplicationMapper;
import com.vitorlougon.consolidator.portfolio.domain.model.Wallet;
import com.vitorlougon.consolidator.portfolio.domain.repository.WalletRepository;

@Service 
public class WalletCommandService {
    private final WalletRepository walletRepository;

    public WalletCommandService(WalletRepository repository, WalletQueryService queryService) {
        this.walletRepository = repository;
    }

    private Wallet getWalletOrThrow(Long id) {
        return this.walletRepository.findById(id).orElseThrow(
            () -> new WalletNotFoundException(id)
        );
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

    public WalletApplicationResponse update(WalletCommand command, Long id) {
        Wallet wallet = this.getWalletOrThrow(id);

        wallet.updateAllData(WalletApplicationMapper.toDomain(command));

        this.walletRepository.update(wallet);

        return WalletApplicationResponse.from(wallet);
    }

    public void delete(Long id) {
        if(!this.walletRepository.existsById(id)) {
            throw new WalletNotFoundException(id);
        }

        this.walletRepository.delete(id);
    }
}
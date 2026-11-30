package com.vitorlougon.consolidator.portfolio.api.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vitorlougon.consolidator.portfolio.api.dto.WalletResponse;
import com.vitorlougon.consolidator.portfolio.api.mapper.WalletApiMapper;
import com.vitorlougon.consolidator.portfolio.application.service.WalletQueryService;

@RestController
@RequestMapping("/wallets")
public class WalletController {
    private final WalletQueryService walletQueryService;

    public WalletController(WalletQueryService service) {
        this.walletQueryService = service;
    }

    @GetMapping
    public ResponseEntity<List<WalletResponse>> listAll() {
        List<WalletResponse> response = walletQueryService.listAll().stream().map(WalletApiMapper::toResponse).toList();

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<WalletResponse> findById(@PathVariable Long id) {
        WalletResponse response = WalletApiMapper.toResponse(this.walletQueryService.findById(id));

        return ResponseEntity.ok(response);
    }
}
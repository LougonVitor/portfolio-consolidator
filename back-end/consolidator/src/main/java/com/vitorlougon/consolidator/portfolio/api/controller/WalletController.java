package com.vitorlougon.consolidator.portfolio.api.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vitorlougon.consolidator.portfolio.api.dto.WalletRequest;
import com.vitorlougon.consolidator.portfolio.api.dto.WalletResponse;
import com.vitorlougon.consolidator.portfolio.api.mapper.WalletApiMapper;
import com.vitorlougon.consolidator.portfolio.application.dto.WalletApplicationResponse;
import com.vitorlougon.consolidator.portfolio.application.service.WalletCommandService;
import com.vitorlougon.consolidator.portfolio.application.service.WalletQueryService;

@RestController
@RequestMapping("/wallets")
public class WalletController {
    private final WalletQueryService walletQueryService;
    private final WalletCommandService walletCommandService;

    public WalletController(WalletQueryService queryService, WalletCommandService commandService) {
        this.walletQueryService = queryService;
        this.walletCommandService = commandService;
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

    @PostMapping()
    public ResponseEntity<WalletResponse> create(@RequestBody WalletRequest request) {
        WalletApplicationResponse resposne = this.walletCommandService.create(WalletApiMapper.toCommand(request));
        
        return ResponseEntity.ok(WalletApiMapper.toResponse(resposne));
    }

    @PutMapping("/{id}")
    public ResponseEntity<WalletResponse> update(@RequestBody WalletRequest request, @PathVariable Long id) {
        WalletApplicationResponse response = this.walletCommandService.update(WalletApiMapper.toCommand(request), id);
        
        return ResponseEntity.ok(WalletApiMapper.toResponse(response));
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        this.walletCommandService.delete(id);
    }
}
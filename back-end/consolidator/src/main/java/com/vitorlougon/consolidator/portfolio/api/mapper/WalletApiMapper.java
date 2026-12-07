package com.vitorlougon.consolidator.portfolio.api.mapper;

import com.vitorlougon.consolidator.portfolio.api.dto.WalletRequest;
import com.vitorlougon.consolidator.portfolio.api.dto.WalletResponse;
import com.vitorlougon.consolidator.portfolio.application.dto.WalletApplicationResponse;
import com.vitorlougon.consolidator.portfolio.application.dto.WalletCommand;

public class WalletApiMapper {
    public static WalletResponse toResponse(WalletApplicationResponse applicationResponse) {
        return new WalletResponse(
                applicationResponse.id(),
                applicationResponse.bank(),
                applicationResponse.name()
        );
    }

    public static WalletCommand toCommand(WalletRequest request) {
        return new WalletCommand(
            request.bank(),
            request.name()
        );
    }
}
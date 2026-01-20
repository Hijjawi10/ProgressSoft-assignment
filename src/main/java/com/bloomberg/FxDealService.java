package com.bloomberg;


import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@Slf4j
public class FxDealService {

    @Autowired
    private FxDealRepository repository;

    public FxDeal saveDeal(FxDeal deal) {
        validateDeal(deal);

        if (repository.existsByDealId(deal.getDealId())) {
            throw new DuplicateDealException("Deal already exists: " + deal.getDealId());
        }

        log.info("Saving deal: {}", deal.getDealId());
        return repository.save(deal);
    }

    private void validateDeal(FxDeal deal) {
        if (deal.getDealId() == null || deal.getDealId().isEmpty())
            throw new InvalidDealException("Deal ID is required");

        if (deal.getFromCurrency() == null || deal.getFromCurrency().length() != 3)
            throw new InvalidDealException("Invalid From Currency");

        if (deal.getToCurrency() == null || deal.getToCurrency().length() != 3)
            throw new InvalidDealException("Invalid To Currency");

        if (deal.getDealTimestamp() == null)
            throw new InvalidDealException("Timestamp required");

        if (deal.getAmount() == null || deal.getAmount().compareTo(BigDecimal.ZERO) <= 0)
            throw new InvalidDealException("Amount must be positive");
    }
}
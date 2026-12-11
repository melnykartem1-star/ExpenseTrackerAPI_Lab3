package org.my.expensetrackerapi.dto.account;

import java.math.BigDecimal;

public record AccountResponse(
        Long id,
        Long userId,
        BigDecimal balance
) {}

package org.my.expensetrackerapi.dto.account;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;

public record AccountRequest(
        @NotNull(message = "user_id is required")
        Long userId,

        @PositiveOrZero(message = "initial_balance must be zero or positive")
        BigDecimal initialBalance
) {}
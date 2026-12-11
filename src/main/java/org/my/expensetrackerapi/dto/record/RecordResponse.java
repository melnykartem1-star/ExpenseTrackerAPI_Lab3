package org.my.expensetrackerapi.dto.record;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.math.BigDecimal;
import java.time.Instant;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record RecordResponse(
        Long id,
        Long userId,
        Long categoryId,
        Instant createdAt,
        BigDecimal amount,
        BigDecimal remainingBalance
) {}

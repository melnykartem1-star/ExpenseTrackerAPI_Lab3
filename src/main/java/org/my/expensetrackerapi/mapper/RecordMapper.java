package org.my.expensetrackerapi.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.my.expensetrackerapi.dto.record.RecordRequest;
import org.my.expensetrackerapi.dto.record.RecordResponse;
import org.my.expensetrackerapi.entity.ExpenseRecord;

import java.math.BigDecimal;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface RecordMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "user", ignore = true)
    @Mapping(target = "category", ignore = true)
    @Mapping(target = "createdAt", expression = "java(java.time.Instant.now())")
    ExpenseRecord toEntity(RecordRequest request);

    @Mapping(target = "userId", source = "user.id")
    @Mapping(target = "categoryId", source = "category.id")
    @Mapping(target = "remainingBalance", ignore = true)
    RecordResponse toResponse(ExpenseRecord record);

    @Mapping(target = "userId", source = "record.user.id")
    @Mapping(target = "categoryId", source = "record.category.id")
    @Mapping(target = "remainingBalance", source = "remainingBalance")
    RecordResponse toResponseWithBalance(ExpenseRecord record, BigDecimal remainingBalance);
}
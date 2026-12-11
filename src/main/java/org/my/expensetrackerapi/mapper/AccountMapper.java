package org.my.expensetrackerapi.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.my.expensetrackerapi.dto.account.AccountResponse;
import org.my.expensetrackerapi.entity.Account;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface AccountMapper {
    @Mapping(target = "userId", source = "user.id")
    AccountResponse toResponse(Account account);
}

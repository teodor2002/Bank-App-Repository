package com.igs.BankDB.rest.mapper;

import com.igs.BankDB.db.account.AccountEntity;
import org.mapstruct.Mapper;
import com.igs.BankDB.rest.model.AccountDTO;

@Mapper(componentModel = "spring")
public interface AccountMapper {
    AccountDTO toDTO(AccountEntity entity);
    AccountEntity toEntity(AccountDTO dto);
}

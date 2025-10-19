package com.challenge.bankaccount.infrastructure.mapper;

import com.challenge.bankaccount.domain.model.BankAccountModel;
import com.challenge.bankaccount.infrastructure.persistence.entity.BankAccountEntity;
import org.mapstruct.Mapper;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface BankAccountMapper {
    BankAccountModel toBankAccountModel(BankAccountEntity bankAccountEntity);
    BankAccountEntity toBankAccountEntity(BankAccountModel bankAccountModel);
}

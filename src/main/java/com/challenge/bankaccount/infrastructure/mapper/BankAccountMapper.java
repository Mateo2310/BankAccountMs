package com.challenge.bankaccount.infrastructure.mapper;

import com.challenge.bankaccount.presentation.dto.BankAccountRequestDTO;
import com.challenge.bankaccount.presentation.dto.BankAccountResponseDTO;
import com.challenge.bankaccount.domain.model.BankAccountModel;
import com.challenge.bankaccount.infrastructure.persistence.entity.BankAccountEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring",
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface BankAccountMapper {
    BankAccountModel toBankAccountModel(BankAccountEntity bankAccountEntity);
    BankAccountEntity toBankAccountEntity(BankAccountModel bankAccountModel);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "balance", ignore = true)
    @Mapping(target = "accountNumber", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    BankAccountModel toBankAccountModel(BankAccountRequestDTO bankAccountRequestDTO);

    BankAccountResponseDTO toBankAccountResponseDTO(BankAccountModel bankAccountModel);
}

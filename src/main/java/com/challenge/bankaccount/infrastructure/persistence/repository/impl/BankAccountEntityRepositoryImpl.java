package com.challenge.bankaccount.infrastructure.persistence.repository.impl;

import com.challenge.bankaccount.domain.interfaces.BankAccountModelRepositoryInterface;
import com.challenge.bankaccount.domain.model.BankAccountModel;
import com.challenge.bankaccount.infrastructure.mapper.BankAccountMapper;
import com.challenge.bankaccount.infrastructure.persistence.entity.BankAccountEntity;
import com.challenge.bankaccount.infrastructure.persistence.repository.interfaces.BankAccountEntityRepositoryInterface;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class BankAccountEntityRepositoryImpl implements BankAccountModelRepositoryInterface {
    private final BankAccountEntityRepositoryInterface bankAccountEntityRepository;
    private final BankAccountMapper bankAccountMapper;
    @Override
    public BankAccountModel save(BankAccountModel bankAccountModel) {
        BankAccountEntity bankAccountEntity = this.bankAccountEntityRepository.save(this.bankAccountMapper.toBankAccountEntity(bankAccountModel));
        return this.bankAccountMapper.toBankAccountModel(bankAccountEntity);
    }

    @Override
    public Optional<BankAccountModel> findBankAccountById(Long id) {
        BankAccountModel bankAccountModel = this.bankAccountMapper.toBankAccountModel(this.bankAccountEntityRepository.findById(id).orElse(null));
        return Optional.ofNullable(bankAccountModel);
    }

    @Override
    public Optional<BankAccountModel> findBankAccountByAccountNumberAndClientId(String accountNumber, Long clientId) {
        BankAccountModel bankAccountModel = this.bankAccountMapper.toBankAccountModel(this.bankAccountEntityRepository.findBankAccountEntityByAccountNumberAndClientId(accountNumber, clientId).orElse(null));
        return Optional.ofNullable(bankAccountModel);
    }

    @Override
    public Optional<BankAccountModel> findBankAccountByIdAndClientId(Long id, Long clientId) {
        BankAccountModel bankAccountModel = this.bankAccountMapper.toBankAccountModel(this.bankAccountEntityRepository.findBankAccountEntityByIdAndClientId(id, clientId).orElse(null));
        return Optional.ofNullable(bankAccountModel);
    }

    @Override
    public List<BankAccountModel> findBankAccountByClientId(Long clientId) {
        return this.bankAccountEntityRepository.findBankAccountEntityByClientId(clientId).stream()
                .map(this.bankAccountMapper::toBankAccountModel)
                .toList();
    }

    @Override
    public void deleteBankAccountById(Long id) {
        this.bankAccountEntityRepository.deleteById(id);
    }

    @Override
    public void deleteBankAccountByAccountNumber(String accountNumber, Long clientId) {
        this.bankAccountEntityRepository.deleteBankAccountEntityByAccountNumberAndClientId(accountNumber, clientId);
    }

    @Override
    public void deleteBankAccountByClientIdAndId(Long clientId, Long id) {
        this.bankAccountEntityRepository.deleteBankAccountEntityByClientIdAndId(clientId, id);
    }

}

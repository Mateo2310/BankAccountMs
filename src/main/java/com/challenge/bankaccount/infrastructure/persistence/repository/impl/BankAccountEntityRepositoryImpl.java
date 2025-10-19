package com.challenge.bankaccount.infrastructure.persistence.repository.impl;

import com.challenge.bankaccount.domain.interfaces.BankAccountModelRepositoryInterface;
import com.challenge.bankaccount.domain.model.BankAccountModel;
import com.challenge.bankaccount.infrastructure.mapper.BankAccountMapper;
import com.challenge.bankaccount.infrastructure.persistence.repository.interfaces.BankAccountEntityRepositoryInterface;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class BankAccountEntityRepositoryImpl implements BankAccountModelRepositoryInterface {
    private final BankAccountEntityRepositoryInterface bankAccountEntityRepository;
    private final BankAccountMapper bankAccountMapper;
    @Override
    public void save(BankAccountModel bankAccountModel) {
        this.bankAccountEntityRepository.save(this.bankAccountMapper.toBankAccountEntity(bankAccountModel));
    }

    @Override
    public BankAccountModel getBankAccountById(Long id) {
        return null;
    }

    @Override
    public BankAccountModel getBankAccountByAccountNumber(String accountNumber) {
        return null;
    }

    @Override
    public List<BankAccountModel> getBankAccountByClientId(Long clientId) {
        return null;
    }

    @Override
    public void deleteBankAccountById(Long id) {

    }

    @Override
    public void deleteBankAccountByAccountNumber(String accountNumber) {

    }

    @Override
    public void deleteBankAccountByClientId(Long clientId) {

    }

    @Override
    public void depositAmount(String accountNumber, Double amount) {

    }

    @Override
    public void withdrawAmount(String accountNumber, Double amount) {

    }

    @Override
    public List<BankAccountModel> getAllBankAccountsByClientId(Long clientId) {
        return List.of();
    }
}

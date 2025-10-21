package com.challenge.bankaccount.domain.interfaces;

import com.challenge.bankaccount.domain.model.BankAccountModel;

import java.util.List;
import java.util.Optional;

public interface BankAccountModelRepositoryInterface {
    BankAccountModel save (BankAccountModel bankAccountModel);
    Optional<BankAccountModel> findBankAccountById(Long id);
    Optional<BankAccountModel> findBankAccountByAccountNumberAndClientId(String accountNumber, Long clientId);
    Optional<BankAccountModel> findBankAccountByIdAndClientId(Long id, Long clientId);
    List<BankAccountModel> findBankAccountByClientId(Long clientId);
    void deleteBankAccountById(Long id);
    void deleteBankAccountByAccountNumber(String accountNumber, Long clientId);
    void deleteBankAccountByClientIdAndId(Long clientId, Long id);
}

package com.challenge.bankaccount.application.service.interfaces;

import com.challenge.bankaccount.domain.model.BankAccountModel;

import java.math.BigDecimal;
import java.util.List;

public interface BankAccountServiceInterface {
    BankAccountModel save(BankAccountModel bankAccountModel);
    BankAccountModel findBankAccountByAccountNumberAndClientId(String accountNumber, Long clientId);
    BankAccountModel findBankAccountById(Long id);
    BankAccountModel findBankAccountByIdAndClientId(Long id, Long clientId);
    List<BankAccountModel> findBankAccountByClientId(Long clientId);
    void deleteBankAccountById(Long id);
    void deleteBankAccountByAccountNumberAndClientId(String accountNumber, Long clientId);
    void deleteBankAccountByIdAndClientId(Long id, Long clientId);
    void depositAmount(String accountNumber, BigDecimal amount, Long clientId);
    void withdrawAmount(String accountNumber, BigDecimal amount, Long clientId);
}

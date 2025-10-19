package com.challenge.bankaccount.domain.interfaces;

import com.challenge.bankaccount.domain.model.BankAccountModel;

import java.util.List;

public interface BankAccountModelRepositoryInterface {
    void save (BankAccountModel bankAccountModel);
    BankAccountModel getBankAccountById(Long id);
    BankAccountModel getBankAccountByAccountNumber(String accountNumber);
    List<BankAccountModel> getBankAccountByClientId(Long clientId);
    void deleteBankAccountById(Long id);
    void deleteBankAccountByAccountNumber(String accountNumber);
    void deleteBankAccountByClientId(Long clientId);
    void depositAmount(String accountNumber, Double amount);
    void withdrawAmount(String accountNumber, Double amount);
    List<BankAccountModel> getAllBankAccountsByClientId(Long clientId);

}

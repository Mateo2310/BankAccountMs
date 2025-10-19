package com.challenge.bankaccount.infrastructure.persistence.repository.interfaces;

import com.challenge.bankaccount.infrastructure.persistence.entity.BankAccountEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BankAccountEntityRepositoryInterface extends JpaRepository<BankAccountEntity, Long> {
    Optional<BankAccountEntity> findBankAccountEntityByAccountNumber(String accountNumber);
    Optional<BankAccountEntity> findBankAccountEntityById(Long id);
    List<BankAccountEntity> findBankAccountEntityByClientId(Long clientId);
    List<BankAccountEntity> findAllByClientId(Long clientId);
    void deleteBankAccountEntityById(Long id);
    void deleteBankAccountEntityByAccountNumber(String accountNumber);
    void deleteBankAccountEntityByClientId(Long clientId);
}

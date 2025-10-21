package com.challenge.bankaccount.infrastructure.persistence.repository.interfaces;

import com.challenge.bankaccount.infrastructure.persistence.entity.BankAccountEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BankAccountEntityRepositoryInterface extends JpaRepository<BankAccountEntity, Long> {
    Optional<BankAccountEntity> findBankAccountEntityByAccountNumberAndClientId(String accountNumber, Long clientId);
    Optional<BankAccountEntity> findBankAccountEntityByIdAndClientId(Long id, Long clientId);
    List<BankAccountEntity> findBankAccountEntityByClientId(Long clientId);
    void deleteBankAccountEntityByAccountNumberAndClientId(String accountNumber, Long clientId);
    void deleteBankAccountEntityByClientIdAndId(Long clientId, Long id);
}

package com.challenge.bankaccount.domain.model;

import com.challenge.bankaccount.domain.exception.BusinessException;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.math.BigDecimal;
import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

@Data
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class BankAccountModel {
    private Long id;
    private String accountNumber;
    private BigDecimal balance;
    private Long clientId;
    private AccountType accountType;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public BankAccountModel(Long clientId, AccountType accountType) {
        this.clientId = clientId;
        this.accountType = accountType;
        this.accountNumber = this.generateAccountNumber();
        this.balance = BigDecimal.ZERO;
    }

    private String generateAccountNumber() {
        AtomicLong counter = new AtomicLong(System.currentTimeMillis());
        long timestamp = counter.incrementAndGet();
        SecureRandom random = new SecureRandom();
        int randomPart = random.nextInt(9000) + 1000;
        String accountNumber = String.format("%d%04d", timestamp, randomPart);
        int desiredLength = 16;
        if (accountNumber.length() > desiredLength) {
            return accountNumber.substring(accountNumber.length() - desiredLength);
        } else {
            return String.format("%0" + desiredLength + "d", Long.parseLong(accountNumber));
        }
    }

    public void deposit(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) throw new BusinessException("El valor no puede ser menor que cero o cero");
        this.balance = this.balance.add(amount);
    }

    public void withdraw(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) throw new BusinessException("El valor no puede ser menor que cero o cero");
        if (amount.compareTo(this.balance) > 0) throw new BusinessException("El monto a retirar es mayor del que posee la cuenta");
        this.balance = this.balance.subtract(amount);
    }
}

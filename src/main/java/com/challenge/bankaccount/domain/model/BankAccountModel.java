package com.challenge.bankaccount.domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.math.BigDecimal;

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
}

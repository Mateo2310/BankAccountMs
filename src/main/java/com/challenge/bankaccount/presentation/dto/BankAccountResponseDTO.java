package com.challenge.bankaccount.presentation.dto;

import com.challenge.bankaccount.domain.model.AccountType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.math.BigDecimal;

@Data
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class BankAccountResponseDTO {
    private Long id;
    private String accountNumber;
    private BigDecimal balance;
    private Long clientId;
    private AccountType accountType;
}

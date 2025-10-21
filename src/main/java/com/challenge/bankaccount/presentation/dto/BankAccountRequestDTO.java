package com.challenge.bankaccount.presentation.dto;

import com.challenge.bankaccount.domain.model.AccountType;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class BankAccountRequestDTO {
    @NotNull(message = "El id del cliente es obligatorio")
    private Long clientId;

    @NotNull(message = "El tipo de cuenta es obligatorio")
    private AccountType accountType;
}

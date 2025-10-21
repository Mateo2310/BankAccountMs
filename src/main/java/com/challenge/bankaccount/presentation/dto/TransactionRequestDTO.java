package com.challenge.bankaccount.presentation.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.math.BigDecimal;

@Data
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class TransactionRequestDTO {
    @NotNull(message = "El monto es obligatorio")
    @DecimalMin(value = "0.01", message = "El monto debe ser positivo.")
    private BigDecimal amount;

    @NotNull(message = "El numero de cuenta es obligatorio")
    @NotBlank(message = "El numero de cuenta es obligatorio")
    private String accountNumber;

    @NotNull(message = "El id de cliente es obligatorio")
    private Long clientId;
}

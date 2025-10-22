package com.challenge.bankaccount.application;

import com.challenge.bankaccount.application.service.impl.BankAccountServiceImpl;
import com.challenge.bankaccount.domain.exception.AccountDuplicatedException;
import com.challenge.bankaccount.domain.exception.BusinessException;
import com.challenge.bankaccount.domain.interfaces.BankAccountModelRepositoryInterface;
import com.challenge.bankaccount.domain.model.AccountType;
import com.challenge.bankaccount.domain.model.BankAccountModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class BankAccountServiceTest {

    @Mock
    private BankAccountModelRepositoryInterface bankAccountModelRepository;

    @InjectMocks
    private BankAccountServiceImpl bankAccountService;

    private BankAccountModel bankAccount;

    private static final Long CLIENT_ID_VALIDO = 100L;
    private static final Long CLIENT_ID_INVALIDO = 999L;

    @BeforeEach
    void setUp() {
        bankAccount = new BankAccountModel(CLIENT_ID_VALIDO, AccountType.CURRENT_ACCOUNT);
    }

    @Test
    void shouldCreateAccountSuccessfully() {
        // 1. Configuración del Mock: Cuando se busque por número, que retorne vacío (no existe)
        when(this.bankAccountModelRepository.findBankAccountByAccountNumberAndClientId(this.bankAccount.getAccountNumber(), this.bankAccount.getClientId())).thenReturn(Optional.empty());

        // 2. Configuración del Mock: Cuando se guarde, que retorne la cuenta
        when(this.bankAccountModelRepository.save(any(BankAccountModel.class))).thenReturn(this.bankAccount);

        // Ejecución
        BankAccountModel savedCuenta = this.bankAccountService.save(this.bankAccount);

        // Verificación
        assertNotNull(savedCuenta, "El método save no debe retornar null.");
        assertEquals(this.bankAccount.getAccountNumber(), savedCuenta.getAccountNumber());
        verify(this.bankAccountModelRepository, times(1)).save(any(BankAccountModel.class));
    }

    @Test
    void shouldThrowExceptionWhenAccountExists() {
        // 1. Configuración del Mock: Cuando se busque por número, que retorne la cuenta (ya existe)
        when(this.bankAccountModelRepository.findBankAccountByAccountNumberAndClientId(this.bankAccount.getAccountNumber(), CLIENT_ID_VALIDO)).thenReturn(Optional.of(bankAccount));

        // Verificación de la Excepción
        assertThrows(AccountDuplicatedException.class, () -> {
            this.bankAccountService.save(this.bankAccount);
        });

        // Asegurarse de que el metodo save nunca fue llamado
        verify(this.bankAccountModelRepository, never()).save(any(BankAccountModel.class));
    }

    @Test
    void depositShouldIncreaseBalance() {
        // Configuración inicial
        BigDecimal initialBalance = this.bankAccount.getBalance();
        BigDecimal depositAmount = BigDecimal.valueOf(500);

        // 1. MOCK FIND: Simulamos que SÍ existe (retorna un Optional con la cuenta)
        when(this.bankAccountModelRepository.findBankAccountByAccountNumberAndClientId(this.bankAccount.getAccountNumber(), CLIENT_ID_VALIDO))
                .thenReturn(Optional.of(this.bankAccount));

        // Ejecución del depósito
        this.bankAccountService.depositAmount(this.bankAccount.getAccountNumber(), depositAmount, CLIENT_ID_VALIDO);

        // Verificación
        assertEquals(initialBalance.add(depositAmount), this.bankAccount.getBalance(), "El balance después del depósito no es correcto.");
    }

    @Test
    void shouldThrowExceptionWhenDepositAmountIsZeroOrNegative() {
        // Monto a depositar: Cero
        BigDecimal zeroAmount = BigDecimal.valueOf(-500);
        this.bankAccount.setBalance(BigDecimal.valueOf(500));

        // Verificación de la Excepción
        assertThrows(BusinessException.class, () -> {
            this.bankAccount.deposit(zeroAmount);
        }, "Debe lanzar BusinessException para montos de depósito iguales a cero.");

        // Verificar que el saldo no cambió (opcional, pero buena práctica)
        assertEquals(new BigDecimal(500), this.bankAccount.getBalance());
    }

    @Test
    void shouldThrowExceptionWhenWithdrawAmountIsNegative() {
        // Monto a retirar: Negativo
        BigDecimal negativeAmount = new BigDecimal(-10);
        this.bankAccount.setBalance(BigDecimal.valueOf(500));

        // Verificación de la Excepción
        assertThrows(BusinessException.class, () -> {
            this.bankAccount.withdraw(negativeAmount);
        }, "Debe lanzar BusinessException para montos de retiro negativos.");

        // Verificar que el saldo no cambió
        assertEquals(new BigDecimal(500), this.bankAccount.getBalance());
    }
}

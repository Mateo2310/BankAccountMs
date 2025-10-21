package com.challenge.bankaccount.application;

import com.challenge.bankaccount.application.service.impl.BankAccountServiceImpl;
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
        assertThrows(BusinessException.class, () -> {
            this.bankAccountService.save(this.bankAccount);
        });

        // Asegurarse de que el método save nunca fue llamado
        verify(this.bankAccountModelRepository, never()).save(any(BankAccountModel.class));
    }
}

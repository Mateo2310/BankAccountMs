package com.challenge.bankaccount.application.service.impl;

import com.challenge.bankaccount.application.service.interfaces.BankAccountServiceInterface;
import com.challenge.bankaccount.domain.exception.AccountDuplicatedException;
import com.challenge.bankaccount.domain.exception.BusinessException;
import com.challenge.bankaccount.domain.exception.DatabaseUnavailableException;
import com.challenge.bankaccount.domain.exception.ResourceNotFoundException;
import com.challenge.bankaccount.domain.interfaces.BankAccountModelRepositoryInterface;
import com.challenge.bankaccount.domain.model.BankAccountModel;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.CannotCreateTransactionException;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BankAccountServiceImpl implements BankAccountServiceInterface {
    private final BankAccountModelRepositoryInterface bankAccountModelRepository;
    private final Logger logger = LoggerFactory.getLogger(this.getClass());

    @Override
    public BankAccountModel save(BankAccountModel bankAccountModel) {
        try {
            this.bankAccountModelRepository.findBankAccountByAccountNumberAndClientId(bankAccountModel.getAccountNumber(), bankAccountModel.getClientId())
                    .ifPresent(bankAccount -> { throw new AccountDuplicatedException("Bank account already exists"); });
            return this.bankAccountModelRepository.save(bankAccountModel);
        } catch (DataIntegrityViolationException e) {
            this.logger.error("Error de tipo DataIntegrityViolationException al intentar guardar una cuenta de banco: {}", e.getMessage());
            throw new BusinessException("Violación de integridad al guardar la cuenta de banco");
        } catch (CannotCreateTransactionException cctex) {
            this.logger.error("Error de tipo CannotCreateTransactionException  al intentar guardar una cuenta de banco: {}", cctex.getMessage());
            throw new DatabaseUnavailableException("No se pudo conectar con la base de datos");
        }
    }

    @Override
    public BankAccountModel findBankAccountByAccountNumberAndClientId(String accountNumber, Long clientId) {
        try {
            return this.bankAccountModelRepository.findBankAccountByAccountNumberAndClientId(accountNumber, clientId).orElseThrow(() -> new ResourceNotFoundException("La cuenta no existe"));
        } catch (DataIntegrityViolationException e) {
            this.logger.error("Error de tipo DataIntegrityViolationException  al intentar obtener una cuenta de banco: {}", e.getMessage());
            throw new BusinessException("Violación de integridad al obtener la cuenta");
        } catch (CannotCreateTransactionException cctex) {
            this.logger.error("Error de tipo CannotCreateTransactionException  al intentar obtener una cuenta de banco: {}", cctex.getMessage());
            throw new DatabaseUnavailableException("No se pudo conectar con la base de datos");
        }
    }

    @Override
    public BankAccountModel findBankAccountById(Long id) {
        try {
            return this.bankAccountModelRepository.findBankAccountById(id).orElseThrow(() -> new ResourceNotFoundException("La cuenta no existe"));
        } catch (DataIntegrityViolationException e) {
            this.logger.error("Error de tipo DataIntegrityViolationException  al intentar obtener una cuenta de banco: {}", e.getMessage());
            throw new BusinessException("Violación de integridad al obtener la cuenta");
        } catch (CannotCreateTransactionException cctex) {
            this.logger.error("Error de tipo CannotCreateTransactionException  al intentar obtener una cuenta de banco: {}", cctex.getMessage());
            throw new DatabaseUnavailableException("No se pudo conectar con la base de datos");
        }
    }

    @Override
    public BankAccountModel findBankAccountByIdAndClientId(Long id, Long clientId) {
        try {
            return this.bankAccountModelRepository.findBankAccountByIdAndClientId(id, clientId).orElseThrow(() -> new ResourceNotFoundException("La cuenta no existe"));
        } catch (DataIntegrityViolationException e) {
            this.logger.error("Error de tipo DataIntegrityViolationException  al intentar obtener una cuenta de banco: {}", e.getMessage());
            throw new BusinessException("Violación de integridad al obtener la cuenta");
        } catch (CannotCreateTransactionException cctex) {
            this.logger.error("Error de tipo CannotCreateTransactionException  al intentar obtener una cuenta de banco: {}", cctex.getMessage());
            throw new DatabaseUnavailableException("No se pudo conectar con la base de datos");
        }
    }

    @Override
    public List<BankAccountModel> findBankAccountByClientId(Long clientId) {
        try {
            return this.bankAccountModelRepository.findBankAccountByClientId(clientId);
        } catch (DataIntegrityViolationException e) {
            this.logger.error("Error de tipo DataIntegrityViolationException  al intentar obtener las cuentas bancarias: {}", e.getMessage());
            throw new BusinessException("Violación de integridad al obtener las cuentas bancarias");
        } catch (CannotCreateTransactionException cctex) {
            this.logger.error("Error de tipo CannotCreateTransactionException  al intentar obtener las cuentas bancarias: {}", cctex.getMessage());
            throw new DatabaseUnavailableException("No se pudo conectar con la base de datos");
        }
    }

    @Override
    public void deleteBankAccountById(Long id) {
        try {
            this.bankAccountModelRepository.deleteBankAccountById(id);
        } catch (DataIntegrityViolationException e) {
            this.logger.error("Error de tipo DataIntegrityViolationException al intentar eliminar la cuentas bancaria: {}", e.getMessage());
            throw new BusinessException("Violación de integridad al intentar eliminar la cuenta bancaria");
        } catch (CannotCreateTransactionException cctex) {
            this.logger.error("Error de tipo CannotCreateTransactionException al intentar eliminar la cuentas bancaria: {}", cctex.getMessage());
            throw new DatabaseUnavailableException("No se pudo conectar con la base de datos");
        }
    }

    @Override
    public void deleteBankAccountByAccountNumberAndClientId(String accountNumber, Long clientId) {
        try {
            this.bankAccountModelRepository.deleteBankAccountByAccountNumber(accountNumber, clientId);
        } catch (DataIntegrityViolationException e) {
            this.logger.error("Error de tipo DataIntegrityViolationException al intentar eliminar la cuentas bancaria: {}", e.getMessage());
            throw new BusinessException("Violación de integridad al intentar eliminar la cuentas bancaria");
        } catch (CannotCreateTransactionException cctex) {
            this.logger.error("Error de tipo CannotCreateTransactionException al intentar eliminar la cuentas bancaria: {}", cctex.getMessage());
            throw new DatabaseUnavailableException("No se pudo conectar con la base de datos");
        }
    }

    @Override
    public void deleteBankAccountByIdAndClientId(Long id, Long clientId) {
        try {
            this.bankAccountModelRepository.deleteBankAccountByClientIdAndId(id, clientId);
        } catch (DataIntegrityViolationException e) {
            this.logger.error("Error de tipo DataIntegrityViolationException al intentar eliminar la cuentas bancaria: {}", e.getMessage());
            throw new BusinessException("Violación de integridad al intentar eliminar la cuentas bancaria");
        } catch (CannotCreateTransactionException cctex) {
            this.logger.error("Error de tipo CannotCreateTransactionException al intentar eliminar la cuentas bancaria: {}", cctex.getMessage());
            throw new DatabaseUnavailableException("No se pudo conectar con la base de datos");
        }
    }

    @Override
    public void depositAmount(String accountNumber, BigDecimal amount, Long clientId) {
        try {
            BankAccountModel bankAccountModel = this.bankAccountModelRepository.findBankAccountByAccountNumberAndClientId(accountNumber, clientId).orElseThrow(() -> new BusinessException("No se encontro la cuenta bancaria solicitada"));
            bankAccountModel.deposit(amount);
            this.bankAccountModelRepository.save(bankAccountModel);
        } catch (DataIntegrityViolationException e) {
            this.logger.error("Error de tipo DataIntegrityViolationException al intentar depositar en la cuentas bancaria: {}", e.getMessage());
            throw new BusinessException("Violación de integridad al intentar depositar en la cuentas bancaria la cuentas bancaria");
        } catch (CannotCreateTransactionException cctex) {
            this.logger.error("Error de tipo CannotCreateTransactionException al intentar depositar en la cuentas bancaria: {}", cctex.getMessage());
            throw new DatabaseUnavailableException("No se pudo conectar con la base de datos");
        }
    }

    @Override
    public void withdrawAmount(String accountNumber, BigDecimal amount, Long clientId) {
        try {
            BankAccountModel bankAccountModel = this.bankAccountModelRepository.findBankAccountByAccountNumberAndClientId(accountNumber, clientId).orElseThrow(() -> new BusinessException("No se encontro la cuenta bancaria solicitada"));
            bankAccountModel.withdraw(amount);
            this.bankAccountModelRepository.save(bankAccountModel);
        } catch (DataIntegrityViolationException e) {
            this.logger.error("Error de tipo DataIntegrityViolationException al intentar retirar de la cuentas bancaria: {}", e.getMessage());
            throw new BusinessException("Violación de integridad al intentar depositar en la cuentas bancaria la cuentas bancaria");
        } catch (CannotCreateTransactionException cctex) {
            this.logger.error("Error de tipo CannotCreateTransactionException al intentar retirar de la cuentas bancaria: {}", cctex.getMessage());
            throw new DatabaseUnavailableException("No se pudo conectar con la base de datos");
        }
    }
}

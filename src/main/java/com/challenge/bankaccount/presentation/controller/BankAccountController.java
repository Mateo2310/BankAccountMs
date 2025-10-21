package com.challenge.bankaccount.presentation.controller;

import com.challenge.bankaccount.domain.model.BankAccountModel;
import com.challenge.bankaccount.infrastructure.mapper.BankAccountMapper;
import com.challenge.bankaccount.presentation.dto.BankAccountRequestDTO;
import com.challenge.bankaccount.presentation.dto.BankAccountResponseDTO;
import com.challenge.bankaccount.presentation.dto.TransactionRequestDTO;
import com.challenge.bankaccount.presentation.dto.ResponseGeneric;
import com.challenge.bankaccount.application.service.interfaces.BankAccountServiceInterface;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bankAccounts")
@RequiredArgsConstructor
public class BankAccountController {
    private final BankAccountServiceInterface bankAccountServiceInterface;
    private final BankAccountMapper bankAccountMapper;

    @PostMapping
    public ResponseEntity<?> createBankAccount(@RequestBody @Valid BankAccountRequestDTO bankAccountRequestDTO) {
        BankAccountModel  bankAccountModel = this.bankAccountMapper.toBankAccountModel(bankAccountRequestDTO);
        BankAccountModel bankAccountModelSaved  = this.bankAccountServiceInterface.save(bankAccountModel);
        return ResponseEntity.ok().body(new ResponseGeneric<>("success", "Bank Account created", "Account number: " + bankAccountModelSaved.getAccountNumber()));
    }

    @PostMapping("/deposit")
    public ResponseEntity<?> deposit(@RequestBody @Valid TransactionRequestDTO transactionRequestDTO) {
        this.bankAccountServiceInterface.depositAmount(transactionRequestDTO.getAccountNumber(), transactionRequestDTO.getAmount(), transactionRequestDTO.getClientId());
        return ResponseEntity.ok().body(new ResponseGeneric<>("success", "Deposited into Bank Account", null));
    }

    @PostMapping("/withdraw")
    public ResponseEntity<?> withdraw(@RequestBody @Valid TransactionRequestDTO transactionRequestDTO) {
        this.bankAccountServiceInterface.withdrawAmount(transactionRequestDTO.getAccountNumber(), transactionRequestDTO.getAmount(), transactionRequestDTO.getClientId());
        return ResponseEntity.ok().body(new ResponseGeneric<>("success", "Withdrawn of Bank Account", null));
    }

    @GetMapping("/{clientId}")
    public ResponseEntity<?> getAllBankAccounts(@PathVariable("clientId") Long clientId) {
        return ResponseEntity.ok().body(new  ResponseGeneric<>("success", "Bank Accounts", this.bankAccountServiceInterface.findBankAccountByClientId(clientId)));
    }

    @GetMapping("/{accountNumber}/{clientId}")
    public ResponseEntity<?> getBankAccount(@PathVariable("accountNumber") String accountNumber, @PathVariable("clientId") Long clientId) {
        return ResponseEntity.ok().body(new ResponseGeneric<>("success", "Bank Account", this.bankAccountServiceInterface.findBankAccountByAccountNumberAndClientId(accountNumber, clientId)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getBankAccountById(@PathVariable("id") Long id) {
        BankAccountModel bankAccountModel = this.bankAccountServiceInterface.findBankAccountById(id);
        BankAccountResponseDTO bankAccountResponseDTO = this.bankAccountMapper.toBankAccountResponseDTO(bankAccountModel);
        return ResponseEntity.ok().body(new ResponseGeneric<>("success", "Bank Account", bankAccountResponseDTO));
    }

    @GetMapping("/{id}/{clientId}")
    public ResponseEntity<?> getBankAccountByIdAndClientId(@PathVariable("id") Long id, @PathVariable("clientId") Long clientId) {
        BankAccountModel bankAccountModel = this.bankAccountServiceInterface.findBankAccountByIdAndClientId(id, clientId);
        BankAccountResponseDTO bankAccountResponseDTO = this.bankAccountMapper.toBankAccountResponseDTO(bankAccountModel);
        return ResponseEntity.ok().body(new ResponseGeneric<>("success", "Bank Account with balance", bankAccountResponseDTO.getBalance()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteBankAccountById(@PathVariable("id") Long id) {
        this.bankAccountServiceInterface.deleteBankAccountById(id);
        return ResponseEntity.ok().body(new ResponseGeneric<>("success", "Bank Account deleted", null));
    }

    @DeleteMapping("/{accountNumber}/{clientId}")
    public ResponseEntity<?> deleteBankAccount(@PathVariable("accountNumber") String accountNumber, @PathVariable("clientId") Long clientId) {
        this.bankAccountServiceInterface.deleteBankAccountByAccountNumberAndClientId(accountNumber, clientId);
        return ResponseEntity.ok().body(new ResponseGeneric<>("success", "Bank Account deleted", null));
    }

    @DeleteMapping("/{id}/{clientId}")
    public ResponseEntity<?> deleteBankAccount(@PathVariable("id") Long id, @PathVariable("clientId") Long clientId) {
        this.bankAccountServiceInterface.deleteBankAccountByIdAndClientId(id, clientId);
        return ResponseEntity.ok().body(new ResponseGeneric<>("success", "Bank Account deleted", null));
    }

}

package com.Transactional.Practical.Controller;

import com.Transactional.Practical.DTOs.AccountDTO;
import com.Transactional.Practical.DTOs.TransferRequest;
import com.Transactional.Practical.Service.AccountService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/account")
public class AccountController {

    @Autowired
    private AccountService accountService;

    @PostMapping
    public AccountDTO createAccount(@Valid @RequestBody AccountDTO accountDTO){
        return accountService.createAccountService(accountDTO);
    }

    @GetMapping
    public List<AccountDTO> getAllAccount(){

        return accountService.getAllAccountService();

    }

    @GetMapping("/{id}")
    public AccountDTO getAccountById(@PathVariable Long id){

        return accountService.getAccountById(id);

    }

    @PostMapping("/transfer")
    public String transferFunds(@Valid @RequestBody TransferRequest request){
        return accountService.transfer(request);
    }

}

package com.Transactional.Practical.Service;


import com.Transactional.Practical.DTOs.AccountDTO;
import com.Transactional.Practical.DTOs.TransferRequest;
import com.Transactional.Practical.Entity.Account;
import com.Transactional.Practical.Mapper.Mapper;
import com.Transactional.Practical.Repository.UserAccountRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AccountService {

    @Autowired
    private Mapper mapper;
    @Autowired
    private UserAccountRepository userAccountRepository;

    public AccountDTO createAccountService(AccountDTO accountDTO){

        Account account = mapper.toAccountEntity(accountDTO);
        var result = userAccountRepository.save(account);

        return mapper.toAccountDto(result);

    }

    public List<AccountDTO> getAllAccountService(){

        return userAccountRepository
                .findAll()
                .stream()
                .map(account -> mapper.toAccountDto(account))
                .toList();
    }

    public AccountDTO getAccountById(Long id){

        Account account = userAccountRepository.findById(id).orElseThrow(() -> new RuntimeException("Account not found"));
        return mapper.toAccountDto(account);
    }

    @Transactional
    public String transfer(TransferRequest request){
        //get and check if the sender account exists
        Account from = userAccountRepository.findById(request.getFromAccountId()).orElseThrow(() -> new RuntimeException("account not found"));

        //get and check if receiver account exists
        Account to = userAccountRepository.findById(request.getToAccountId()).orElseThrow(() -> new RuntimeException("account not found"));

        if(from.getBalance() < request.getAmount()){
            throw new RuntimeException("insufficient funds");
        }

        //debit
        from.setBalance(from.getBalance() - request.getAmount());
        userAccountRepository.save(from);

        //credit
        to.setBalance(to.getBalance() + request.getAmount());
        userAccountRepository.save(to);

        return "transfer successful";


    }
}

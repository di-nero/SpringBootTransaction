package com.Transactional.Practical.Mapper;

import com.Transactional.Practical.DTOs.AccountDTO;
import com.Transactional.Practical.Entity.Account;
import org.springframework.stereotype.Component;

@Component
public class Mapper {

    public AccountDTO toAccountDto(Account account){

        AccountDTO accountDTO = new AccountDTO();
        accountDTO.setOwnerName(account.getOwnerName());
        accountDTO.setBalance(account.getBalance());

        return accountDTO;
    }

    public Account toAccountEntity(AccountDTO accountDTO){

        Account account = new Account();

        account.setOwnerName(accountDTO.getOwnerName());
        account.setBalance(accountDTO.getBalance());

        return account;

    }


}

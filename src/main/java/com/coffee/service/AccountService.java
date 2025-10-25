package com.coffee.service;

import com.coffee.entity.Account;
import com.coffee.repository.AccountRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AccountService {

    @Autowired
    private AccountRepo accountRepo;

    public Account authenticate(String email, String password) {

        Account acc = accountRepo.findByEmail(email);

        if (acc == null) {
            return null;
        }

        if (!acc.getPassword().equals(password)) {
            return null;
        }

        if (acc.getRole() == 3) {
            return null;
        }

        return acc;
    }

    public void saveAccount(Account account) {
        accountRepo.save(account);
    }


}

package com.coffee.repository;

import com.coffee.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepo extends JpaRepository<Account, Integer> {

    public Account findByEmail(String email);

}

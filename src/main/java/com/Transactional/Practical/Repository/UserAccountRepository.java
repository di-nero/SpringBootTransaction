package com.Transactional.Practical.Repository;

import com.Transactional.Practical.Entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserAccountRepository extends JpaRepository<Account, Long> {
}

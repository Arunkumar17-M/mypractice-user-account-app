package com.useraccount.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.useraccount.entity.UserAccount;

public interface UserAccountRepository extends JpaRepository<UserAccount, Integer>{

	boolean deleteById(int userId);
}

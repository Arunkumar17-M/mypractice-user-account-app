package com.useraccount.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import com.useraccount.entity.UserAccount;

import jakarta.transaction.Transactional;

public interface UserAccountRepository extends JpaRepository<UserAccount, Integer>{

	@Modifying
	@Transactional
	@Query("update UserAccount set activeSw=:status")
	public void updateUserAccStatus(Integer userId, String status);
}

package com.useraccount.service.impl;

import java.util.List;
import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.useraccount.entity.UserAccount;
import com.useraccount.repository.UserAccountRepository;
import com.useraccount.service.UserService;

@Service
public class UserServiceImpl implements UserService{
	
	@Autowired
	public UserAccountRepository userRepo;

	@Override
	public String saveOrUpdateUserAccount(UserAccount userAcc) {
		
		// this is ok but no need of more function but good approach.
		// didn't done code for add new object because the id is not auto generative so will not be object creation.
		return Objects.nonNull(userRepo.save(userAcc))? "Success" : "Failed";
	}

	@Override
	public List<UserAccount> getAllUserAccounts() {
		return userRepo.findAll();
	}

	@Override
	public UserAccount getUserAccount(int userId) {
		return userRepo.findById(userId).get();
	}

	@Override
	public boolean deleteUserAcc(int userId) {
		return userRepo.deleteById(userId); // there will not be boolean if fail then there will be error we need to use try catch
	}

	@Override
	public boolean updateUserAccStatus(int userId, String status) {
		//logic is wrong
		UserAccount userAccount = getUserAccount(userId);
		userAccount.setActive_sw(status);
		return userRepo.save(userAccount).equals(userAccount);
	}

	
}

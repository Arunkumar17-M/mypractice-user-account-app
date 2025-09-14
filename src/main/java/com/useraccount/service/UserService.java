package com.useraccount.service;

import java.util.List;

import com.useraccount.entity.UserAccount;

public interface UserService {

	public String saveOrUpdateUserAccount(UserAccount userAcc);
	
	public List<UserAccount> getAllUserAccounts();
	
	public UserAccount getUserAccount(int userId);
	
	public boolean deleteUserAcc(int userId);
	
	public boolean updateUserAccStatus(int userId, String status);
	
}

package com.useraccount.service;

import java.util.List;

import com.useraccount.entity.UserAccount;

public interface UserService {

	public String saveOrUpdateUserAcc(UserAccount userAcc);
	
	public List<UserAccount> getAllUserAccounts();
	
	public UserAccount getUserAcc(Integer userId);
	
	public boolean deleteUserAcc(Integer userId);
	
	public boolean updateUserAccStatus(Integer userId, String status);
	
}

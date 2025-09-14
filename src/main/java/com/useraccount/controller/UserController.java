package com.useraccount.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import com.useraccount.entity.UserAccount;
import com.useraccount.service.UserService;

@Controller
public class UserController {

	@Autowired
	public UserService userService;
	
	@RequestMapping(value = "/", method = RequestMethod.GET)
	@ResponseBody
	public List<UserAccount> getAllUserAccount(){
		return userService.getAllUserAccounts();
	}
}

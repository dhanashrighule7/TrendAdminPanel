package com.TrendAdminPanel.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.TrendAdminPanel.adportal.entity.AdPortalUser;
import com.TrendAdminPanel.service.AdportalUserService;

@RestController
@RequestMapping("/api/adportal/user")
public class AdPortalUserController {

	private final AdportalUserService userService;

	@Autowired
	public AdPortalUserController(AdportalUserService userService) {
		this.userService = userService;
	}

	@GetMapping("/getAllUsers")
	public List<AdPortalUser> getAllUsers() {
		return userService.getAllUsers();
	}
}

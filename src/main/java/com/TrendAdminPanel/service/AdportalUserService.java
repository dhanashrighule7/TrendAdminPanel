package com.TrendAdminPanel.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.TrendAdminPanel.adportal.entity.AdPortalUser;
import com.TrendAdminPanel.adportal.repository.AdPortalUserRepository;

@Service
public class AdportalUserService {

	private final AdPortalUserRepository userRepository;

	public AdportalUserService(AdPortalUserRepository userRepository) {
		
		this.userRepository = userRepository;
		
	}

	public List<AdPortalUser> getAllUsers() {
		
		return userRepository.findAll();

	}
}

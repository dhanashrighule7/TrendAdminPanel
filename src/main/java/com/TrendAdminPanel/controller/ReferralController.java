package com.TrendAdminPanel.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.TrendAdminPanel.exception.ApiResponse;
import com.TrendAdminPanel.service.ReferralService;

@RestController
@RequestMapping("/api/referral")
public class ReferralController {

	@Autowired
	private ReferralService referralService;

	@PostMapping("/generate")
	public ResponseEntity<?> generateReferralLink(@RequestParam String projectName, @RequestParam Long adminId) {
		ApiResponse<?> referralUrl = referralService.createReferralLink(projectName, adminId);
		return ResponseEntity.ok(referralUrl);
	}

}

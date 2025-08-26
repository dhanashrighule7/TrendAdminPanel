package com.TrendAdminPanel.controller;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.apache.commons.text.RandomStringGenerator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.TrendAdminPanel.entity.AdminUser;
import com.TrendAdminPanel.entity.Status;
import com.TrendAdminPanel.exception.AppException;
import com.TrendAdminPanel.repository.AdminUserRepository;

import jakarta.transaction.Transactional;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

	@Autowired
	AdminUserRepository adminUserRepository;

	@CrossOrigin(origins = { "http://localhost:3000" })
	@PostMapping("/sendOtp")
	@Transactional
	public String sendEmail(@RequestParam String email) {

		AdminUser admin = adminUserRepository.findByEmail(email);
		if (admin == null) {
			throw new AppException("User does not exist", HttpStatus.CONFLICT);
		}

		System.err.println("User Found:::::::");
		System.out.println(admin.toString());

		RandomStringGenerator generator = new RandomStringGenerator.Builder().withinRange('0', '9').build();
		String generate = generator.generate(6);
//		String subject = "Welcome to AdPortal";
//		String msg = "Dear " + admin.getUsername() + ",\nYour OTP is: " + generate;

		admin.setOtp(generate);
		admin.setOtpCreationTime(LocalDateTime.now());
		System.out.println("OTP::" + generate);

//	    investorService.sendMail(msg, subject, email);

		adminUserRepository.save(admin);
		return "OTP sent successfully....!!!!";
	}

	@CrossOrigin(origins = { "http://localhost:3000" })
	@PostMapping("/registerOrLogin")
	@Transactional
	public ResponseEntity<?> registerOrLogin(@RequestParam String email) {

		AdminUser admin = adminUserRepository.findByEmail(email);

		String message;

		if (admin == null) {
			// Register new user
			admin = new AdminUser();
			admin.setEmail(email);
			admin.setRole("Admin");
			admin.setStatus(Status.UnBlock);
			message = "User registered successfully and OTP sent";
		} else {
			message = "User exists, OTP sent for login";
		}

		// Generate OTP
		RandomStringGenerator generator = new RandomStringGenerator.Builder().withinRange('0', '9').build();
		String otp = generator.generate(6);
		System.out.println(otp);
		admin.setOtp(otp);
		admin.setOtpCreationTime(LocalDateTime.now());

		adminUserRepository.save(admin);
		System.out.println("OTP for " + email + " is: " + otp);

		// Send mail logic here (if required)
		// investorService.sendMail("Your OTP is " + otp, "AdPortal Login", email);

//		return "OTP sent successfully to " + email;

		Map<String, Object> response = new HashMap<>();
		response.put("email", email);
		response.put("adminId", admin.getAdminId());
		response.put("role", admin.getRole());
		response.put("status", admin.getStatus());

		return ResponseEntity.ok(response);
	}

	@PostMapping("/verifyOtp")
	public ResponseEntity<?> verifyOtp(@RequestParam String email, @RequestParam String otp) {
		AdminUser admin = adminUserRepository.findByEmail(email);
		if (admin == null) {
			throw new AppException("User does not exist", HttpStatus.NOT_FOUND);
		}

		if (!otp.equals(admin.getOtp())) {
			throw new AppException("Invalid OTP", HttpStatus.UNAUTHORIZED);
		}

		// OTP Expiry check (valid for 5 mins)
		if (admin.getOtpCreationTime().isBefore(LocalDateTime.now().minusMinutes(5))) {
			throw new AppException("OTP expired", HttpStatus.UNAUTHORIZED);
		}

		Map<String, Object> response = new HashMap<>();
		response.put("email", email);
		response.put("adminId", admin.getAdminId());

		return ResponseEntity.ok(response);
	}

}

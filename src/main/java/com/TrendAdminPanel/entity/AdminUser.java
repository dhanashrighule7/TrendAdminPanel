package com.TrendAdminPanel.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;

@Entity
public class AdminUser {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long adminId;

	@Column(unique = true)
	private String email;

	private long createdOn;

	private long editedOn;

	private String role;

	private String otp;

	@Enumerated(EnumType.STRING)
	@Column(name = "status", length = 100)
	private Status status;

	private LocalDateTime otpCreationTime;

	public long getAdminId() {
		return adminId;
	}

	public void setAdminId(long adminId) {
		this.adminId = adminId;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public long getCreatedOn() {
		return createdOn;
	}

	public void setCreatedOn(long createdOn) {
		this.createdOn = createdOn;
	}

	public long getEditedOn() {
		return editedOn;
	}

	public void setEditedOn(long editedOn) {
		this.editedOn = editedOn;
	}

	public LocalDateTime getOtpCreationTime() {
		return otpCreationTime;
	}

	public void setOtpCreationTime(LocalDateTime otpCreationTime) {
		this.otpCreationTime = otpCreationTime;
	}

	@PrePersist
	protected void prePersistFunction() {
		this.createdOn = System.currentTimeMillis();
		this.editedOn = System.currentTimeMillis();
	}

	@PreUpdate
	protected void preUpdateFunction() {
		this.editedOn = System.currentTimeMillis();
	}

	public AdminUser() {
		super();
	}

	public String getOtp() {
		return otp;
	}

	public void setOtp(String otp) {
		this.otp = otp;
	}

	public Status getStatus() {
		return status;
	}

	public void setStatus(Status status) {
		this.status = status;
	}

	public AdminUser(long adminId, String email, long createdOn, long editedOn, String role, String otp, Status status,
			LocalDateTime otpCreationTime) {
		super();
		this.adminId = adminId;
		this.email = email;
		this.createdOn = createdOn;
		this.editedOn = editedOn;
		this.role = role;
		this.otp = otp;
		this.status = status;
		this.otpCreationTime = otpCreationTime;
	}

	@Override
	public String toString() {
		return "AdminUser [adminId=" + adminId + ", email=" + email + ", createdOn=" + createdOn + ", editedOn="
				+ editedOn + ", role=" + role + ", otp=" + otp + ", status=" + status + ", otpCreationTime="
				+ otpCreationTime + "]";
	}

}

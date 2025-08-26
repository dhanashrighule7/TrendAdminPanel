package com.TrendAdminPanel.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;

@Entity
@Table(name = "referral_history")
public class ReferralHistory {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long referralHistoryId;

	private Long referralLinkId;

	private Long userId; // which user joined via this link

	private String userName;

	private String projectName; // adportal or investor

	private long createdOn;

	private long editedOn;

	private long userRole;

	private String notes;

	public Long getReferralLinkId() {
		return referralLinkId;
	}

	public void setReferralLinkId(Long referralLinkId) {
		this.referralLinkId = referralLinkId;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public String getProjectName() {
		return projectName;
	}

	public void setProjectName(String projectName) {
		this.projectName = projectName;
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

	public long getUserRole() {
		return userRole;
	}

	public void setUserRole(long userRole) {
		this.userRole = userRole;
	}

	public Long getReferralHistoryId() {
		return referralHistoryId;
	}

	public void setReferralHistoryId(Long referralHistoryId) {
		this.referralHistoryId = referralHistoryId;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getNotes() {
		return notes;
	}

	public void setNotes(String notes) {
		this.notes = notes;
	}

	public ReferralHistory() {
		super();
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

	public ReferralHistory(Long referralHistoryId, Long referralLinkId, Long userId, String userName,
			String projectName, long createdOn, long editedOn, long userRole, String notes) {
		super();
		this.referralHistoryId = referralHistoryId;
		this.referralLinkId = referralLinkId;
		this.userId = userId;
		this.userName = userName;
		this.projectName = projectName;
		this.createdOn = createdOn;
		this.editedOn = editedOn;
		this.userRole = userRole;
		this.notes = notes;
	}

	@Override
	public String toString() {
		return "ReferralHistory [referralHistoryId=" + referralHistoryId + ", referralLinkId=" + referralLinkId
				+ ", userId=" + userId + ", userName=" + userName + ", projectName=" + projectName + ", createdOn="
				+ createdOn + ", editedOn=" + editedOn + ", userRole=" + userRole + ", notes=" + notes + "]";
	}
}

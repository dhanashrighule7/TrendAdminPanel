package com.TrendAdminPanel.trendpad.entity;

import org.springframework.data.mongodb.core.mapping.Document;

import jakarta.persistence.Id;

@Document(collection = "referral_history")
public class TrendpadReferralHistory {

	@Id
	private String trendpaReferralHistoryId;

	private Long referralLinkId;

	private Long userId; // which user joined via this link
	private String userName;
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

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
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

	public String getNotes() {
		return notes;
	}

	public void setNotes(String notes) {
		this.notes = notes;
	}

	public TrendpadReferralHistory() {
		super();
	}

	public TrendpadReferralHistory(String trendpaReferralHistoryId, Long referralLinkId, Long userId, String userName,
			long createdOn, long editedOn, long userRole, String notes) {
		super();
		this.trendpaReferralHistoryId = trendpaReferralHistoryId;
		this.referralLinkId = referralLinkId;
		this.userId = userId;
		this.userName = userName;
		this.createdOn = createdOn;
		this.editedOn = editedOn;
		this.userRole = userRole;
		this.notes = notes;
	}

	@Override
	public String toString() {
		return "TrendpadReferralHistory [trendpaReferralHistoryId=" + trendpaReferralHistoryId + ", referralLinkId="
				+ referralLinkId + ", userId=" + userId + ", userName=" + userName + ", createdOn=" + createdOn
				+ ", editedOn=" + editedOn + ", userRole=" + userRole + ", notes=" + notes + "]";
	}

}

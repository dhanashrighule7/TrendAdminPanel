package com.TrendAdminPanel.trendpad.entity;

import org.springframework.data.mongodb.core.mapping.Document;

import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;

@Document(collection = "referral_link")
public class TrendpadReferralLink {

	@Id
	private String trendpaReferralLinkId;

	private String projectName;

	private String referralUrl;

	private long adminId;

	private long createdOn;

	private long editedOn;

	public String getProjectName() {
		return projectName;
	}

	public void setProjectName(String projectName) {
		this.projectName = projectName;
	}

	public String getReferralUrl() {
		return referralUrl;
	}

	public void setReferralUrl(String referralUrl) {
		this.referralUrl = referralUrl;
	}

	public long getAdminId() {
		return adminId;
	}

	public void setAdminId(long adminId) {
		this.adminId = adminId;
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

	@PrePersist
	protected void prePersistFunction() {
		this.createdOn = System.currentTimeMillis();
		this.editedOn = System.currentTimeMillis();
	}

	@PreUpdate
	protected void preUpdateFunction() {
		this.editedOn = System.currentTimeMillis();
	}

	public TrendpadReferralLink() {
		super();
	}

	public String getTrendpaReferralLinkId() {
		return trendpaReferralLinkId;
	}

	public void setTrendpaReferralLinkId(String trendpaReferralLinkId) {
		this.trendpaReferralLinkId = trendpaReferralLinkId;
	}

	public TrendpadReferralLink(String trendpaReferralLinkId, String projectName, String referralUrl, long adminId,
			long createdOn, long editedOn) {
		super();
		this.trendpaReferralLinkId = trendpaReferralLinkId;
		this.projectName = projectName;
		this.referralUrl = referralUrl;
		this.adminId = adminId;
		this.createdOn = createdOn;
		this.editedOn = editedOn;
	}

	@Override
	public String toString() {
		return "TrendpadReferralLink [trendpaReferralLinkId=" + trendpaReferralLinkId + ", projectName=" + projectName
				+ ", referralUrl=" + referralUrl + ", adminId=" + adminId + ", createdOn=" + createdOn + ", editedOn="
				+ editedOn + "]";
	}

}

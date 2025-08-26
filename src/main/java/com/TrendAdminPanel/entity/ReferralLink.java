package com.TrendAdminPanel.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;

@Entity
@Table(name = "referral_link")
public class ReferralLink {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long referralLinkId;

	private String projectName; // adportal or investor
	private String referralUrl; // complete link
	private long adminId;
	private long createdOn;
	private long editedOn;

	public long getReferralLinkId() {
		return referralLinkId;
	}

	public void setReferralLinkId(long referralLinkId) {
		this.referralLinkId = referralLinkId;
	}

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

	public ReferralLink() {
		super();
	}
	
	public ReferralLink(long referralLinkId, String projectName, String referralUrl, long adminId, long createdOn,
			long editedOn) {
		super();
		this.referralLinkId = referralLinkId;
		this.projectName = projectName;
		this.referralUrl = referralUrl;
		this.adminId = adminId;
		this.createdOn = createdOn;
		this.editedOn = editedOn;
	}

	@Override
	public String toString() {
		return "ReferralLink [referralLinkId=" + referralLinkId + ", projectName=" + projectName + ", referralUrl="
				+ referralUrl + ", adminId=" + adminId + ", createdOn=" + createdOn + ", editedOn=" + editedOn + "]";
	}

}

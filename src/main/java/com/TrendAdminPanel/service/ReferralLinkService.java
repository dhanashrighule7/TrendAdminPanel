package com.TrendAdminPanel.service;

import com.TrendAdminPanel.entity.ReferralLink;

public interface ReferralLinkService {

	ReferralLink createReferralLink(String projectName, Long adminId);

	// ReferralHistory saveReferralHistory(Long referralLinkId, String action, Long
	// adminId);
}

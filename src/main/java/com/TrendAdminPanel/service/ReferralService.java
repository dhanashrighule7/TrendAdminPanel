package com.TrendAdminPanel.service;

import com.TrendAdminPanel.exception.ApiResponse;

public interface ReferralService {
	ApiResponse<?> createReferralLink(String projectName, Long adminId);

//	void recordReferralHistory(String projectName, String ipAddress, String userAgent);
}

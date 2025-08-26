package com.TrendAdminPanel.service;

import com.TrendAdminPanel.entity.ReferralLink;
import com.TrendAdminPanel.exception.ApiResponse;
import com.TrendAdminPanel.adportal.entity.AdportalReferralLink;
import com.TrendAdminPanel.adportal.repository.AdportalReferralRepository;
import com.TrendAdminPanel.repository.ReferralRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ReferralServiceImpl implements ReferralService {

//	@Value("${app.base.url.adportal}")
//	private String adportalBaseUrl;
//
//	@Value("${app.base.url.investor}")
//	private String investorBaseUrl;

	private String baseUrl = "http://adportal.com/ref/";

	@Autowired
	private ReferralRepository referralRepository;

	@Autowired
	private AdportalReferralRepository adportalReferralRepository;

//	@Autowired
//	private InvestorReferralRepository investorReferralRepository;

	@Override
	public ApiResponse<String> createReferralLink(String projectName, Long adminId) {
		String referralUrl = baseUrl + "?project=" + projectName;

		long currentTime = System.currentTimeMillis();

		// Save in TrendAdminPanel DB
		ReferralLink mainLink = new ReferralLink();
		mainLink.setProjectName(projectName);
		mainLink.setReferralUrl(referralUrl);
		mainLink.setAdminId(adminId);
		mainLink.setCreatedOn(currentTime);
		referralRepository.save(mainLink);

		// Save in project-specific DB
		switch (projectName.toLowerCase()) {
		case "adportal":
			AdportalReferralLink adportalLink = new AdportalReferralLink();
			adportalLink.setReferralUrl(referralUrl);
			adportalLink.setAdminId(adminId);
			adportalLink.setCreatedOn(currentTime);
			adportalReferralRepository.save(adportalLink);
			break;


		default:
			throw new IllegalArgumentException("Invalid project name");
		}

		return new ApiResponse<>(true, "Referral link generated successfully", referralUrl);
	}

//    @Override
//    public void recordReferralHistory(String projectName, String ipAddress, String userAgent) {
//        // When user visits via referral link, record history
//        long currentTime = System.currentTimeMillis();
//
//        switch (projectName.toLowerCase()) {
//            case "adportal":
//                AdportalReferralHistory adHistory = new AdportalReferralHistory();
//                adHistory.setIpAddress(ipAddress);
//                adHistory.setUserAgent(userAgent);
//                adHistory.setVisitedOn(currentTime);
//                // Save in AdPortal DB
//                break;
//
//            case "investor":
//                InvestorReferralHistory invHistory = new InvestorReferralHistory();
//                invHistory.setIpAddress(ipAddress);
//                invHistory.setUserAgent(userAgent);
//                invHistory.setVisitedOn(currentTime);
//                // Save in Investor DB
//                break;
//        }
//    }
}

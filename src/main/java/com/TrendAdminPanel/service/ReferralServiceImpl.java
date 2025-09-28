package com.TrendAdminPanel.service;

import com.TrendAdminPanel.entity.ReferralLink;
import com.TrendAdminPanel.exception.ApiResponse;
import com.TrendAdminPanel.adportal.entity.AdportalReferralLink;
import com.TrendAdminPanel.adportal.repository.AdportalReferralRepository;
import com.TrendAdminPanel.repository.ReferralRepository;
import com.TrendAdminPanel.trendpad.entity.TrendpadReferralLink;
import com.TrendAdminPanel.trendpad.repository.TrendpadReferralLinkRepository;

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
	private String baseUrlAdportal = "	https://advertiser.trendads.ai/";

	@Autowired
	private ReferralRepository referralRepository;

	@Autowired
	private AdportalReferralRepository adportalReferralRepository;

	@Autowired
	private TrendpadReferralLinkRepository trendpadReferralRepository;
//	@Autowired
//	private InvestorReferralRepository investorReferralRepository;

	@Override
	public ApiResponse<String> createReferralLink(String projectName, Long adminId) {

		long currentTime = System.currentTimeMillis();
		String referralUrl;

		// Decide base URL per project
		switch (projectName.toLowerCase()) {
		case "adportal":
			referralUrl = "http://adportal.com/ref?project=" + projectName;

			AdportalReferralLink adportalLink = new AdportalReferralLink();
			adportalLink.setReferralUrl(referralUrl);
			adportalLink.setAdminId(adminId);
			adportalLink.setProjectName(projectName);
			adportalLink.setCreatedOn(currentTime);
			adportalLink.setEditedOn(currentTime);
			adportalReferralRepository.save(adportalLink);
			break;

		case "trendpad":
			referralUrl = "http://trendpad.com/ref?project=" + projectName;

			TrendpadReferralLink trendpadLink = new TrendpadReferralLink();
			trendpadLink.setReferralUrl(referralUrl);
			trendpadLink.setProjectName(projectName);
			trendpadLink.setAdminId(adminId);
			trendpadLink.setCreatedOn(currentTime);
			trendpadLink.setEditedOn(currentTime);
			trendpadReferralRepository.save(trendpadLink);
			break;

		default:
			throw new IllegalArgumentException("Invalid project name");
		}

		// Save in TrendAdminPanel main DB
		ReferralLink mainLink = new ReferralLink();
		mainLink.setProjectName(projectName);
		mainLink.setReferralUrl(referralUrl);
		mainLink.setAdminId(adminId);
		mainLink.setCreatedOn(currentTime);
		referralRepository.save(mainLink);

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

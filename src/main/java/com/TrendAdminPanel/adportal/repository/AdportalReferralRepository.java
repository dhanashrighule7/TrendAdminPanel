package com.TrendAdminPanel.adportal.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.TrendAdminPanel.adportal.entity.AdportalReferralLink;

@Repository
public interface AdportalReferralRepository extends JpaRepository<AdportalReferralLink, Long> {

}

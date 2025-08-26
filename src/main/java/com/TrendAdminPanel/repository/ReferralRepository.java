package com.TrendAdminPanel.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.TrendAdminPanel.entity.ReferralLink;

@Repository
public interface ReferralRepository extends JpaRepository<ReferralLink, Long> {

	ReferralLink findByProjectName(String projectName);

}

package com.TrendAdminPanel.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.TrendAdminPanel.entity.ReferralHistory;

@Repository
public interface ReferralHistoryRepository extends JpaRepository<ReferralHistory, Long> {

}

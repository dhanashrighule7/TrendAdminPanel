package com.TrendAdminPanel.trendpad.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.TrendAdminPanel.trendpad.entity.TrendpadReferralHistory;

//@Repository
public interface TrendpadReferralHistoryRepository extends MongoRepository<TrendpadReferralHistory, String> {

}

package com.TrendAdminPanel.trendpad.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.TrendAdminPanel.trendpad.entity.TrendpadReferralLink;

//@Repository
public interface TrendpadReferralLinkRepository extends MongoRepository<TrendpadReferralLink, String> {

}

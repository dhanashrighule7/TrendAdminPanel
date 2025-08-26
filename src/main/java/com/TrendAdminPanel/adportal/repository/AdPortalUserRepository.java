package com.TrendAdminPanel.adportal.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.TrendAdminPanel.adportal.entity.AdPortalUser;

@Repository
public interface AdPortalUserRepository extends JpaRepository<AdPortalUser, Long> {
}

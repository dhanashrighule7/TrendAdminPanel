package com.TrendAdminPanel.repository;

import com.TrendAdminPanel.entity.AdminUser;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AdminUserRepository extends JpaRepository<AdminUser, Long> {

	AdminUser findByEmail(String email);
}

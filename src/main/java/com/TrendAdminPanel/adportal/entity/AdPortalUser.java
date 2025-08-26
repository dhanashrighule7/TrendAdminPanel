package com.TrendAdminPanel.adportal.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "user")
public class AdPortalUser {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String username;
	private String email;

	private String role;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	@Override
	public String toString() {
		return "AdPortalUser [id=" + id + ", username=" + username + ", email=" + email + ", role=" + role + "]";
	}

	public AdPortalUser(Long id, String username, String email, String role) {
		super();
		this.id = id;
		this.username = username;
		this.email = email;
		this.role = role;
	}

	public AdPortalUser() {
		super();
	}

}

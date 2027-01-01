package com.skylerlink.resumesite.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "social_links")
@Getter
@Setter
@NoArgsConstructor
public class SocialLink {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false)
	private String label;

	@Column(nullable = false)
	private String displayUrl;

	@Column(nullable = false)
	private String url;

	@Column(name = "display_order", nullable = false)
	private int displayOrder;

	public SocialLink(String label, String displayUrl, String url, int displayOrder) {
		this.label = label;
		this.displayUrl = displayUrl;
		this.url = url;
		this.displayOrder = displayOrder;
	}

}

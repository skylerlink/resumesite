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
@Table(name = "profiles")
@Getter
@Setter
@NoArgsConstructor
public class Profile {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false)
	private String eyebrow;

	@Column(nullable = false)
	private String name;

	@Column(nullable = false, length = 1000)
	private String summary;

	@Column(nullable = false)
	private String phoneDisplay;

	@Column(nullable = false)
	private String phoneHref;

	@Column(nullable = false)
	private String email;

	@Column(nullable = false)
	private String location;

	public Profile(String eyebrow, String name, String summary, String phoneDisplay, String phoneHref, String email,
			String location) {
		this.eyebrow = eyebrow;
		this.name = name;
		this.summary = summary;
		this.phoneDisplay = phoneDisplay;
		this.phoneHref = phoneHref;
		this.email = email;
		this.location = location;
	}

}

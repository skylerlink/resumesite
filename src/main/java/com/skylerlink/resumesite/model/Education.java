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
@Table(name = "education")
@Getter
@Setter
@NoArgsConstructor
public class Education {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false)
	private String degree;

	@Column(nullable = false)
	private String school;

	@Column(nullable = false)
	private String location;

	@Column(nullable = false)
	private String dates;

	@Column(name = "display_order", nullable = false)
	private int displayOrder;

	public Education(String degree, String school, String location, String dates, int displayOrder) {
		this.degree = degree;
		this.school = school;
		this.location = location;
		this.dates = dates;
		this.displayOrder = displayOrder;
	}

}

package com.skylerlink.resumesite.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OrderColumn;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "experiences")
@Getter
@Setter
@NoArgsConstructor
public class Experience {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false)
	private String company;

	@Column(nullable = false)
	private String location;

	@Column(nullable = false)
	private String role;

	@Column(nullable = false)
	private String dates;

	@Column(name = "display_order", nullable = false)
	private int displayOrder;

	@ElementCollection(fetch = FetchType.EAGER)
	@CollectionTable(name = "experience_bullets", joinColumns = @JoinColumn(name = "experience_id"))
	@OrderColumn(name = "bullet_order")
	@Column(name = "bullet", nullable = false, length = 1000)
	private List<String> bullets = new ArrayList<>();

	public Experience(String company, String location, String role, String dates, int displayOrder,
			List<String> bullets) {
		this.company = company;
		this.location = location;
		this.role = role;
		this.dates = dates;
		this.displayOrder = displayOrder;
		this.bullets = new ArrayList<>(bullets);
	}

}

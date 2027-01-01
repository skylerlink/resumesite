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
@Table(name = "skill_categories")
@Getter
@Setter
@NoArgsConstructor
public class SkillCategory {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false)
	private String category;

	@Column(nullable = false, length = 1000)
	private String items;

	@Column(name = "display_order", nullable = false)
	private int displayOrder;

	public SkillCategory(String category, String items, int displayOrder) {
		this.category = category;
		this.items = items;
		this.displayOrder = displayOrder;
	}

}

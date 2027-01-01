package com.skylerlink.resumesite.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
public class ProjectItem {

	@Column(nullable = false)
	private String name;

	@Column(nullable = false, length = 1000)
	private String description;

	public ProjectItem(String name, String description) {
		this.name = name;
		this.description = description;
	}

}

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
@Table(name = "project_groups")
@Getter
@Setter
@NoArgsConstructor
public class ProjectGroup {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false)
	private String title;

	private String linkLabel;

	private String linkUrl;

	@Column(length = 1000)
	private String description;

	@Column(name = "display_order", nullable = false)
	private int displayOrder;

	@ElementCollection(fetch = FetchType.EAGER)
	@CollectionTable(name = "project_items", joinColumns = @JoinColumn(name = "project_group_id"))
	@OrderColumn(name = "item_order")
	private List<ProjectItem> items = new ArrayList<>();

	public ProjectGroup(String title, String linkLabel, String linkUrl, String description, int displayOrder,
			List<ProjectItem> items) {
		this.title = title;
		this.linkLabel = linkLabel;
		this.linkUrl = linkUrl;
		this.description = description;
		this.displayOrder = displayOrder;
		this.items = new ArrayList<>(items);
	}

}

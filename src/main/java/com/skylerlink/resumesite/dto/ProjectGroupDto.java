package com.skylerlink.resumesite.dto;

import java.util.List;

public record ProjectGroupDto(
		Long id,
		String title,
		String linkLabel,
		String linkUrl,
		String description,
		List<ProjectItemDto> items) {

	public record ProjectItemDto(String name, String description) {
	}

}

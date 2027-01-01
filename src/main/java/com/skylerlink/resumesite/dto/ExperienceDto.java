package com.skylerlink.resumesite.dto;

import java.util.List;

public record ExperienceDto(
		Long id,
		String company,
		String location,
		String role,
		String dates,
		List<String> bullets) {
}

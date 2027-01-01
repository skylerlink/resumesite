package com.skylerlink.resumesite.dto;

public record ProfileDto(
		Long id,
		String eyebrow,
		String name,
		String summary,
		String phoneDisplay,
		String phoneHref,
		String email,
		String location) {
}

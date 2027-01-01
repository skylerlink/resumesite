package com.skylerlink.resumesite.dto;

public record EducationDto(
		Long id,
		String degree,
		String school,
		String location,
		String dates) {
}

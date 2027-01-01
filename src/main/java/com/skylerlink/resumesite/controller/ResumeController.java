package com.skylerlink.resumesite.controller;

import java.util.List;

import com.skylerlink.resumesite.dto.EducationDto;
import com.skylerlink.resumesite.dto.ExperienceDto;
import com.skylerlink.resumesite.dto.ProfileDto;
import com.skylerlink.resumesite.dto.ProjectGroupDto;
import com.skylerlink.resumesite.dto.SkillCategoryDto;
import com.skylerlink.resumesite.dto.SocialLinkDto;
import com.skylerlink.resumesite.service.ResumeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ResumeController {

	private final ResumeService resumeService;

	@GetMapping("/profile")
	public ProfileDto getProfile() {
		return resumeService.getProfile();
	}

	@GetMapping("/experience")
	public List<ExperienceDto> getExperience() {
		return resumeService.getExperiences();
	}

	@GetMapping("/skills")
	public List<SkillCategoryDto> getSkills() {
		return resumeService.getSkills();
	}

	@GetMapping("/projects")
	public List<ProjectGroupDto> getProjects() {
		return resumeService.getProjects();
	}

	@GetMapping("/education")
	public List<EducationDto> getEducation() {
		return resumeService.getEducation();
	}

	@GetMapping("/links")
	public List<SocialLinkDto> getLinks() {
		return resumeService.getLinks();
	}

}

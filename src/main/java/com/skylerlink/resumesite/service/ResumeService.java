package com.skylerlink.resumesite.service;

import java.util.List;

import com.skylerlink.resumesite.dto.EducationDto;
import com.skylerlink.resumesite.dto.ExperienceDto;
import com.skylerlink.resumesite.dto.ProfileDto;
import com.skylerlink.resumesite.dto.ProjectGroupDto;
import com.skylerlink.resumesite.dto.SkillCategoryDto;
import com.skylerlink.resumesite.dto.SocialLinkDto;
import com.skylerlink.resumesite.model.Education;
import com.skylerlink.resumesite.model.Experience;
import com.skylerlink.resumesite.model.Profile;
import com.skylerlink.resumesite.model.ProjectGroup;
import com.skylerlink.resumesite.model.SkillCategory;
import com.skylerlink.resumesite.model.SocialLink;
import com.skylerlink.resumesite.repository.EducationRepository;
import com.skylerlink.resumesite.repository.ExperienceRepository;
import com.skylerlink.resumesite.repository.ProfileRepository;
import com.skylerlink.resumesite.repository.ProjectGroupRepository;
import com.skylerlink.resumesite.repository.SkillCategoryRepository;
import com.skylerlink.resumesite.repository.SocialLinkRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ResumeService {

	private final ProfileRepository profileRepository;
	private final ExperienceRepository experienceRepository;
	private final SkillCategoryRepository skillCategoryRepository;
	private final ProjectGroupRepository projectGroupRepository;
	private final EducationRepository educationRepository;
	private final SocialLinkRepository socialLinkRepository;

	public ProfileDto getProfile() {
		Profile profile = profileRepository.findFirstByOrderByIdAsc()
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Profile not found"));
		return new ProfileDto(
				profile.getId(),
				profile.getEyebrow(),
				profile.getName(),
				profile.getSummary(),
				profile.getPhoneDisplay(),
				profile.getPhoneHref(),
				profile.getEmail(),
				profile.getLocation());
	}

	public List<ExperienceDto> getExperiences() {
		return experienceRepository.findAllByOrderByDisplayOrderAsc().stream()
				.map(this::toExperienceDto)
				.toList();
	}

	public List<SkillCategoryDto> getSkills() {
		return skillCategoryRepository.findAllByOrderByDisplayOrderAsc().stream()
				.map(this::toSkillCategoryDto)
				.toList();
	}

	public List<ProjectGroupDto> getProjects() {
		return projectGroupRepository.findAllByOrderByDisplayOrderAsc().stream()
				.map(this::toProjectGroupDto)
				.toList();
	}

	public List<EducationDto> getEducation() {
		return educationRepository.findAllByOrderByDisplayOrderAsc().stream()
				.map(this::toEducationDto)
				.toList();
	}

	public List<SocialLinkDto> getLinks() {
		return socialLinkRepository.findAllByOrderByDisplayOrderAsc().stream()
				.map(this::toSocialLinkDto)
				.toList();
	}

	private ExperienceDto toExperienceDto(Experience exp) {
		return new ExperienceDto(
				exp.getId(),
				exp.getCompany(),
				exp.getLocation(),
				exp.getRole(),
				exp.getDates(),
				List.copyOf(exp.getBullets()));
	}

	private SkillCategoryDto toSkillCategoryDto(SkillCategory skill) {
		return new SkillCategoryDto(
				skill.getId(),
				skill.getCategory(),
				skill.getItems());
	}

	private ProjectGroupDto toProjectGroupDto(ProjectGroup group) {
		List<ProjectGroupDto.ProjectItemDto> items = group.getItems().stream()
				.map(item -> new ProjectGroupDto.ProjectItemDto(item.getName(), item.getDescription()))
				.toList();
		return new ProjectGroupDto(
				group.getId(),
				group.getTitle(),
				group.getLinkLabel(),
				group.getLinkUrl(),
				group.getDescription(),
				items);
	}

	private EducationDto toEducationDto(Education edu) {
		return new EducationDto(
				edu.getId(),
				edu.getDegree(),
				edu.getSchool(),
				edu.getLocation(),
				edu.getDates());
	}

	private SocialLinkDto toSocialLinkDto(SocialLink link) {
		return new SocialLinkDto(
				link.getId(),
				link.getLabel(),
				link.getDisplayUrl(),
				link.getUrl());
	}

}

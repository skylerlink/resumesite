package com.skylerlink.resumesite.bootstrap;

import java.util.List;

import com.skylerlink.resumesite.model.Education;
import com.skylerlink.resumesite.model.Experience;
import com.skylerlink.resumesite.model.Profile;
import com.skylerlink.resumesite.model.ProjectGroup;
import com.skylerlink.resumesite.model.ProjectItem;
import com.skylerlink.resumesite.model.SkillCategory;
import com.skylerlink.resumesite.model.SocialLink;
import com.skylerlink.resumesite.repository.EducationRepository;
import com.skylerlink.resumesite.repository.ExperienceRepository;
import com.skylerlink.resumesite.repository.ProfileRepository;
import com.skylerlink.resumesite.repository.ProjectGroupRepository;
import com.skylerlink.resumesite.repository.SkillCategoryRepository;
import com.skylerlink.resumesite.repository.SocialLinkRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@RequiredArgsConstructor
public class ResumeDataSeeder implements ApplicationRunner {

	private final ProfileRepository profileRepository;
	private final ExperienceRepository experienceRepository;
	private final SkillCategoryRepository skillCategoryRepository;
	private final ProjectGroupRepository projectGroupRepository;
	private final EducationRepository educationRepository;
	private final SocialLinkRepository socialLinkRepository;

	@Override
	@Transactional
	public void run(ApplicationArguments args) {
		seedProfile();
		seedExperiences();
		seedSkills();
		seedProjects();
		seedEducation();
		seedLinks();
	}

	private void seedProfile() {
		if (profileRepository.count() > 0) {
			return;
		}
		profileRepository.save(new Profile(
				"Software Engineer",
				"Skyler Link",
				"Adaptive Full-Stack Software Engineer with years of experience building highly available enterprise web applications. Proficient in Java (Spring Boot) and React, with a strong background in Agile CI/CD deployments and containerized environments.",
				"(614) 558-3637",
				"tel:+16145583637",
				"skylerlink96@gmail.com",
				"Columbus, Ohio"));
	}

	private void seedExperiences() {
		if (experienceRepository.count() > 0) {
			return;
		}
		experienceRepository.saveAll(List.of(
				new Experience(
						"JPMorganChase",
						"Polaris, OH",
						"Software Engineer",
						"Oct. 2025 – Present",
						1,
						List.of(
								"Engineered and maintained enterprise workflow applications using Groovy and React, automating core business processes and ensuring high availability across sprint cycles.",
								"Architected scalable frontend and backend solutions utilizing Java, TypeScript, and PostgreSQL, adhering to strict enterprise security and documentation standards.",
								"Used Jira for documentation and GitHub for version control.",
								"Applied DevOps practices with Jenkins/Jules CI/CD, AWS, and Kubernetes container management.",
								"Additional technologies: JSON, Camunda 7, Grafana, Spock, PostgreSQL, Ignite cache, and H2.")),
				new Experience(
						"Vargo Solutions",
						"Dublin, OH",
						"Software Engineer",
						"Mar. 2022 – Oct. 2025",
						2,
						List.of(
								"Developed and maintained RESTful web applications in an Agile environment.",
								"Engineered clean, efficient, and well-documented solutions in Java, HTML, CSS, and JavaScript.",
								"Used Jira for documentation and Gitea for version control.",
								"Debugged and troubleshot issues across browsers and devices.",
								"Additional technologies: Handlebars, Lombok, MUI, Recharts, Thymeleaf, SCSS, Ajax, VS Code, IntelliJ IDEA, Git, NPM, and Node.js.")),
				new Experience(
						"Chipotle Mexican Grill",
						"Columbus, OH",
						"IT Help Desk Analyst",
						"Aug. 2020 – Feb. 2022",
						3,
						List.of(
								"Operated as the first point of contact for restaurant and corporate technology needs.",
								"Worked with store managers and corporate users to resolve store network issues.",
								"Partnered with ISP technicians and internal teams to resolve network errors.",
								"Technologies: ServiceNow, CloudGenix SD-WAN, Cisco switches, Cradlepoint WWAN devices, and WAPs."))));
	}

	private void seedSkills() {
		if (skillCategoryRepository.count() > 0) {
			return;
		}
		skillCategoryRepository.saveAll(List.of(
				new SkillCategory("Languages", "Java, JavaScript, TypeScript, HTML/CSS, Python, Bash", 1),
				new SkillCategory("Frameworks", "Spring Boot, React, MUI, Camunda 7", 2),
				new SkillCategory("Infrastructure & Tools", "AWS, Kubernetes, Docker, Jenkins/Jules, Git/GitHub, Jira", 3),
				new SkillCategory("Databases", "PostgreSQL, MySQL, H2", 4)));
	}

	private void seedProjects() {
		if (projectGroupRepository.count() > 0) {
			return;
		}
		projectGroupRepository.saveAll(List.of(
				new ProjectGroup(
						"GitHub Projects",
						"github.com/skylerlink",
						"https://github.com/skylerlink/",
						null,
						1,
						List.of(
								new ProjectItem("TextWordle", "Text-based version of Wordle written in Python."),
								new ProjectItem("interview-app", "Java and JavaScript project for a Vargo Solutions interview."),
								new ProjectItem("OLISApp", "Java web application with an H2 database built for an interview."),
								new ProjectItem("ResumeSite",
										"Full-stack resume website built with Java, Spring Boot, Maven, React, TypeScript, and Vite."))),
				new ProjectGroup(
						"Personal Homelab",
						null,
						null,
						"Run Docker containers on Ubuntu Linux servers; document complex setups, deploy automation with Bash and YAML, and write data extraction scripts for REST APIs. Hands-on experience spans coding, deployment, troubleshooting, and server, storage, and networking hardware.",
						2,
						List.of())));
	}

	private void seedEducation() {
		if (educationRepository.count() > 0) {
			return;
		}
		educationRepository.save(new Education(
				"B.S. in Computer Science",
				"Capital University",
				"Bexley, Ohio",
				"2014 – 2018",
				1));
	}

	private void seedLinks() {
		if (socialLinkRepository.count() > 0) {
			return;
		}
		socialLinkRepository.saveAll(List.of(
				new SocialLink("GitHub", "github.com/skylerlink", "https://github.com/skylerlink/", 1),
				new SocialLink("LinkedIn", "linkedin.com/in/skylerlink", "https://www.linkedin.com/in/skylerlink", 2)));
	}

}

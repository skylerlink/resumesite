package com.skylerlink.resumesite;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.HttpHeaders;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.is;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.options;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class ResumeControllerTests {

	@Autowired
	private MockMvc mockMvc;

	@Test
	void profileEndpointReturnsSeededProfile() throws Exception {
		mockMvc.perform(get("/api/profile"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.name", is("Skyler Link")))
				.andExpect(jsonPath("$.eyebrow", is("Software Engineer")))
				.andExpect(jsonPath("$.email", is("skylerlink96@gmail.com")))
				.andExpect(jsonPath("$.location", is("Columbus, Ohio")));
	}

	@Test
	void experienceEndpointReturnsOrderedJobs() throws Exception {
		mockMvc.perform(get("/api/experience"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$", hasSize(3)))
				.andExpect(jsonPath("$[0].company", is("JPMorganChase")))
				.andExpect(jsonPath("$[0].bullets", hasSize(5)))
				.andExpect(jsonPath("$[1].company", is("Vargo Solutions")))
				.andExpect(jsonPath("$[2].company", is("Chipotle Mexican Grill")));
	}

	@Test
	void skillsEndpointReturnsAllCategories() throws Exception {
		mockMvc.perform(get("/api/skills"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$", hasSize(4)))
				.andExpect(jsonPath("$[0].category", is("Languages")))
				.andExpect(jsonPath("$[3].category", is("Databases")));
	}

	@Test
	void projectsEndpointReturnsProjectGroups() throws Exception {
		mockMvc.perform(get("/api/projects"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$", hasSize(2)))
				.andExpect(jsonPath("$[0].title", is("GitHub Projects")))
				.andExpect(jsonPath("$[0].items", hasSize(4)))
				.andExpect(jsonPath("$[1].title", is("Personal Homelab")));
	}

	@Test
	void educationEndpointReturnsEducationList() throws Exception {
		mockMvc.perform(get("/api/education"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$", hasSize(1)))
				.andExpect(jsonPath("$[0].school", is("Capital University")))
				.andExpect(jsonPath("$[0].degree", is("B.S. in Computer Science")));
	}

	@Test
	void linksEndpointReturnsSocialLinks() throws Exception {
		mockMvc.perform(get("/api/links"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$", hasSize(2)))
				.andExpect(jsonPath("$[0].label", is("GitHub")))
				.andExpect(jsonPath("$[1].label", is("LinkedIn")));
	}

	@Test
	void corsAllowsCloudflarePagesOrigin() throws Exception {
		mockMvc.perform(options("/api/profile")
				.header(HttpHeaders.ORIGIN, "https://skylerlink.com")
				.header(HttpHeaders.ACCESS_CONTROL_REQUEST_METHOD, "GET"))
				.andExpect(status().isOk())
				.andExpect(header().string(HttpHeaders.ACCESS_CONTROL_ALLOW_ORIGIN, "https://skylerlink.com"));
	}

	@Test
	void actuatorHealthEndpointIsExposed() throws Exception {
		mockMvc.perform(get("/actuator/health"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.status", is("UP")));
	}

}

package com.skylerlink.resumesite.repository;

import java.util.List;

import com.skylerlink.resumesite.model.Experience;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExperienceRepository extends JpaRepository<Experience, Long> {

	List<Experience> findAllByOrderByDisplayOrderAsc();

}

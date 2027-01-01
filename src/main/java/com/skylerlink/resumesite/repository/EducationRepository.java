package com.skylerlink.resumesite.repository;

import java.util.List;

import com.skylerlink.resumesite.model.Education;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EducationRepository extends JpaRepository<Education, Long> {

	List<Education> findAllByOrderByDisplayOrderAsc();

}

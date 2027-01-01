package com.skylerlink.resumesite.repository;

import java.util.List;

import com.skylerlink.resumesite.model.SkillCategory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SkillCategoryRepository extends JpaRepository<SkillCategory, Long> {

	List<SkillCategory> findAllByOrderByDisplayOrderAsc();

}

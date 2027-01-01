package com.skylerlink.resumesite.repository;

import java.util.List;

import com.skylerlink.resumesite.model.ProjectGroup;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectGroupRepository extends JpaRepository<ProjectGroup, Long> {

	List<ProjectGroup> findAllByOrderByDisplayOrderAsc();

}

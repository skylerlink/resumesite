package com.skylerlink.resumesite.repository;

import java.util.List;

import com.skylerlink.resumesite.model.SocialLink;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SocialLinkRepository extends JpaRepository<SocialLink, Long> {

	List<SocialLink> findAllByOrderByDisplayOrderAsc();

}

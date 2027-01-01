package com.skylerlink.resumesite.repository;

import java.util.Optional;

import com.skylerlink.resumesite.model.Profile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProfileRepository extends JpaRepository<Profile, Long> {

	Optional<Profile> findFirstByOrderByIdAsc();

}

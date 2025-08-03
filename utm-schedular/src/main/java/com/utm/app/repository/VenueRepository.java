package com.utm.app.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.utm.app.model.Venue;

@Repository
public interface VenueRepository extends JpaRepository<Venue, Long> {
	List<Venue> findBySectionId(Long sectionId);

}

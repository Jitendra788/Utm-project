package com.utm.app.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.utm.app.model.Section;
import com.utm.app.repository.custom.SectionRepositoryCustom;

@Repository
public interface SectionRepository extends JpaRepository<Section, Long>, SectionRepositoryCustom {
	List<Section> findByUserId(long userId);

	List<Section> findByLecturerId(Long id);

}

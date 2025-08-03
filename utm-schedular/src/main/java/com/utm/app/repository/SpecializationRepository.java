package com.utm.app.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.utm.app.model.Specialization;

@Repository
public interface SpecializationRepository extends JpaRepository<Specialization, Long>{

	List<Specialization> findByLecturerId(Long id);

}

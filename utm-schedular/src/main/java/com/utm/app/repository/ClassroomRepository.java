package com.utm.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.utm.app.model.Classroom;

@Repository
public interface ClassroomRepository extends JpaRepository<Classroom, Long>{

}

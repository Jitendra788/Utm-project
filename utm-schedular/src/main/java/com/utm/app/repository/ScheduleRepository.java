package com.utm.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.utm.app.model.Schedule;
@Repository
public interface ScheduleRepository extends JpaRepository<Schedule, Long>{

}

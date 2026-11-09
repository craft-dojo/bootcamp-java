package com.cybersoft.assignjpa1.repository;

import com.cybersoft.assignjpa1.entity.CourseEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CourseRepository extends JpaRepository<CourseEntity, Integer> {

    List<CourseEntity> findByDurationGreaterThan(int duration);
    List<CourseEntity> findByRegistrationsStudentId(int studentId);

}

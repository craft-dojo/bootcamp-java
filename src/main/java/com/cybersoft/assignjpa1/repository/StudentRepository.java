package com.cybersoft.assignjpa1.repository;

import com.cybersoft.assignjpa1.entity.StudentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<StudentEntity, Integer> {

    StudentEntity findByEmail(String email);
}




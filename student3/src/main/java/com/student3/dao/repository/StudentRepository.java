package com.student3.dao.repository;

import com.student3.dao.entity.StudentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StudentRepository extends JpaRepository<StudentEntity,Long> {
    List<StudentEntity> id(Long id);
}

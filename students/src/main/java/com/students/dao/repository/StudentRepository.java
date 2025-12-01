package com.students.dao.repository;

import com.students.dao.entity.StudentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<StudentEntity,Long> {
    @Query(value = "SELECT * FROM student_1 where surname = :surname", nativeQuery = true)
    List<StudentEntity> getAllStudent(String surname);




}

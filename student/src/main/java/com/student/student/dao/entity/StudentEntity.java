package com.student.student.dao.entity;

import com.student.student.utill.enums.ProgrammingLanguage;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "student_table")
@Data
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class StudentEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long Id;
    String name;
    String surname;
    String email;
    Integer age;
    @Enumerated(EnumType.STRING)
    ProgrammingLanguage language;
    Boolean isGraduated;

    @CreationTimestamp
    LocalDateTime createdAt;

    @UpdateTimestamp
    LocalDateTime updateAt;

    public StudentEntity(String name, String surname, Integer age, ProgrammingLanguage language) {
        this.name = name;
        this.surname = surname;
        this.age = age;
        this.language = language;
    }
}


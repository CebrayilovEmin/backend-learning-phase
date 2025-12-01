package com.student.student.dto;

import com.student.student.utill.enums.ProgrammingLanguage;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StudentRequestDto {
    String name;
    String surname;
    Integer age;
    ProgrammingLanguage language;
}

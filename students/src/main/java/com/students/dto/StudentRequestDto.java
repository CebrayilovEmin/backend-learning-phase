package com.students.dto;

import lombok.*;
import lombok.experimental.FieldDefaults;
import org.springframework.validation.annotation.Validated;

@Data
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Validated
@Builder
public class StudentRequestDto {
    String name;
    String surname;
    Integer age;
    String email;
}

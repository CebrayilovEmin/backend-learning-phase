package com.students.dto;

import com.students.util.ExceptionStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ExceptionResponse {
    private ExceptionStatus status;
    private String message;
}

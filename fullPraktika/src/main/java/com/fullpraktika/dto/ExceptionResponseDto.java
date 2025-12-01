package com.fullpraktika.dto;

import com.fullpraktika.util.ExceptionStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ExceptionResponseDto {
    private ExceptionStatus status;
    private String message;
}

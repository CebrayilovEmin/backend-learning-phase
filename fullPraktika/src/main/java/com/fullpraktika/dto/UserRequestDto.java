package com.fullpraktika.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.validation.annotation.Validated;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Validated
public class UserRequestDto {
    String name;
    @Size(min = 8,max = 16, message = "ad minimum 8 maximum 16 uzunluqunda olmalidir")
    String username;
    String surname;
    @Email(message = "a@a.a")
    String email;
    String phoneNumber;
    @Pattern(regexp = "^(?=.*[a-z])(?=.[A-Z])(?=.*\\d)\\w{8,}$",message = "yalniz herf ve reqemden ibaret olmalidir")
    String password;
}

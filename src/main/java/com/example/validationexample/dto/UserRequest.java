package com.example.validationexample.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor(staticName = "build")
public class UserRequest {
    private int userId;
    @NotNull(message = "User Name should not be null")
    private String name;
    @Email(message = " Invalid Email")
    private String email;
    @Pattern(regexp = "^\\d{10}$", message="Invalid Mobile Number")
    private String mobile;
    private String gender;
    @Min(18)
    @Max(60)
    private int age;
    @NotBlank(message="Nationality should not be blank")
    private String nationality;
}

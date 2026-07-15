package com.eauction.RegistrationService.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UserDto {
    @NotBlank(message = "Name Should not be null")
    private String firmName;
    @Email(message = "Please enter valid email")
    private String emailId;
    private String mobileNo;
    private String role;
    private String password;
    private String userId;
    private String isActive;
    private String  userCategory;

}

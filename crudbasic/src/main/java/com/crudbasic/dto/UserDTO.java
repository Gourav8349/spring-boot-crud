package com.crudbasic.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record UserDTO(
        @NotBlank(message = "Name is required") String name,
        @Email(message = "Email should be valid") String email,
        @NotBlank(message = "Phone is required") String phone
) {}

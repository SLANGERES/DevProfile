package com.slangeres.DevVault.Dto.Signup;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SignupRequest {

    @NotBlank
    private String fullname;

    @Email
    private String email;

    @NotBlank
    private String password;
}

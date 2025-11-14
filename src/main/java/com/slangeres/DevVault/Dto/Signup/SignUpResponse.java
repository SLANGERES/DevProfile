package com.slangeres.DevVault.Dto.Signup;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class SignUpResponse{
    private String userId;
    private String message;
}

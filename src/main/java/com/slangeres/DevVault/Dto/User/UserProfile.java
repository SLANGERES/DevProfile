package com.slangeres.DevVault.Dto.User;

import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserProfile {
    private String id;
    private String username;
    private String email;
    private String bio;
    private String profileImage;
    private String publicProfileURL;
    private List<String> techStack;
    private String githubUrl;
    private String linkedinUrl;
    private LocalDateTime createdAt;
}


package com.slangeres.DevVault.Dto.Project;

import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProjectResponse {
    private String id;
    private String userId;
    private String title;
    private String description;
    private List<String> techStack;
    private String githubUrl;
    private String liveUrl;
    private String apiDocUrl;
    private String architectureImage; //s3 link
    private List<String> tags;
    private int likes;
    private int views;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

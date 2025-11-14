package com.slangeres.DevVault.Dto.Project;

import lombok.*;

import java.util.List;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class UpdateProject {
    private String title;
    private String description;
    private List<String> techStack;
    private String githubUrl;
    private String liveUrl;
    private String apiDocUrl;
    private String architectureImage;
    private List<String> tags;
}

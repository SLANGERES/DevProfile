package com.slangeres.DevVault.Dto.Project;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;

import java.util.List;

public class CreateProjectRequest {
    @NotBlank
    private String title;

    @NotBlank
    private String description;

    @NotEmpty
    private List<String> techStack;

    private String githubUrl;
    private String liveUrl;

    private String apiDocUrl; // swagger json link

    private String architectureImage; // S3 link

    private List<String> tags;
}

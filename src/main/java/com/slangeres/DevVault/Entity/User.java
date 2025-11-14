package com.slangeres.DevVault.Entity;

import jakarta.persistence.*;
import lombok.*;

import java.sql.Timestamp;

@Entity
@Getter
@Setter
@AllArgsConstructor
@Builder
@Table(name = "Users")
@NoArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private String id;

    private String fullname;

    @Column(unique = true)
    private String email;

    private String password_hash;

    private String bio;

    private String profile_image;

    private String profileUrl;

    private String github_url;

    private String linkedin_url;

    private String tech_stack;

    private Timestamp createdAt;

    private Timestamp updated_at;
}

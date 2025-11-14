package com.slangeres.DevVault.Entity;

import jakarta.persistence.*;
import lombok.*;

import java.sql.Timestamp;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "Projects")
@Builder
public class Project {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private String id;

    private String user_id;

    private String title;

    private String description;

    private String tech_stack ;

    private String github_url ;

    private String live_url ;

    private String api_doc_url ;

    private String architecture_image ;

    private String likes;

    private String views ;

    private Timestamp created_at ;

    private Timestamp updated_at ;

}

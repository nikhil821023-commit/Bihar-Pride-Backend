package com.bihar.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity @Table(name="future_projects")
@Data @NoArgsConstructor @AllArgsConstructor
public class FutureProject {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String status;
    private Integer percentComplete;
    @Column(columnDefinition="TEXT") private String description;
    private String investment;
    private String imageUrl;
}
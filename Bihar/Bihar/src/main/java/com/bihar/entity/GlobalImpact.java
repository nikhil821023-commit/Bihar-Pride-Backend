package com.bihar.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity @Table(name="global_impacts")
@Data @NoArgsConstructor @AllArgsConstructor
public class GlobalImpact {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    private String reach;
    private String title;
    @Column(columnDefinition="TEXT") private String description;
    private String scale;
    private String icon;
    private String imageUrl;
}
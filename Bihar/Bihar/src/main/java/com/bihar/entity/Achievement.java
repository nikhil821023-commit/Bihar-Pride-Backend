package com.bihar.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity @Table(name="achievements")
@Data @NoArgsConstructor @AllArgsConstructor
public class Achievement {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String field;
    @Column(columnDefinition="TEXT") private String description;
    private String globalImpact;
    private String era;
    private String imageUrl;
}
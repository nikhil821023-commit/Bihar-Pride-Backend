package com.bihar.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity @Table(name="freedom_fighters")
@Data @NoArgsConstructor @AllArgsConstructor
public class FreedomFighter {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String initials;
    private String birthPlace;
    private String period;
    private String district;
    private String role;
    @Column(columnDefinition="TEXT") private String contribution;
    @Column(columnDefinition="TEXT") private String quote;
    @Column(columnDefinition="TEXT") private String facts;
    private String imageUrl;
}
package com.bihar.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity @Table(name="districts")
@Data @NoArgsConstructor @AllArgsConstructor
public class District {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String knownFor;
    @Column(columnDefinition="TEXT") private String fact;
    private String imageUrl;
    private Double latitude;
    private Double longitude;
}
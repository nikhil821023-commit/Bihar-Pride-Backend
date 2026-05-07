package com.bihar.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity @Table(name="ancient_facts")
@Data @NoArgsConstructor @AllArgsConstructor
public class AncientFact {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    private String year;
    private String title;
    @Column(columnDefinition="TEXT") private String description;
    @Column(columnDefinition="TEXT") private String impact;
    private String icon;
    private String imageUrl;
    private String imageCaption;
}
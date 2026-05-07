package com.bihar.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity @Table(name="culture_items")
@Data @NoArgsConstructor @AllArgsConstructor
public class CultureItem {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    private String tag;
    private String title;
    private String icon;
    @Column(columnDefinition="TEXT") private String description;
    private String globalFeat;
    private String imageUrl;
}
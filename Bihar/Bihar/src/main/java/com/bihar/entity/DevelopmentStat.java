package com.bihar.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity @Table(name="development_stats")
@Data @NoArgsConstructor @AllArgsConstructor
public class DevelopmentStat {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    private String sector;
    private String valueBefore;
    private String valueAfter;
    private Integer percentComplete;
    private String icon;
    private String imageUrl;
}
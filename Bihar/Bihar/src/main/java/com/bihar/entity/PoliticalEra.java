package com.bihar.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity @Table(name="political_eras")
@Data @NoArgsConstructor @AllArgsConstructor
public class PoliticalEra {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    private String period;
    private String party;
    private String leader;
    private String colorCode;
    private String rating;
    @Column(columnDefinition="TEXT") private String positives;
    @Column(columnDefinition="TEXT") private String negatives;
    private String leaderImageUrl;
}
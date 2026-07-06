package com.rokiasamake.analyticsservice.healthInsight.entity;

import com.rokiasamake.analyticsservice.prediction.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "health_insights")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HealthInsight extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, unique = true)
    private UUID memberId;

    @Column(nullable = false)
    private Integer globalHealthScore;

    @Column(nullable = false)
    private String riskLevel;

    @Column(columnDefinition = "TEXT")
    private String cycleInsight;

    @Column(columnDefinition = "TEXT")
    private String symptomInsight;

    @Column(columnDefinition = "TEXT")
    private String nutritionInsight;

    @Column(columnDefinition = "TEXT")
    private String emotionInsight;

    @Column(columnDefinition = "TEXT")
    private String generalRecommendation;

}
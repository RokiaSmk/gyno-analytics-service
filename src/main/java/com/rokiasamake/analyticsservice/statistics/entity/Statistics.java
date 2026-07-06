package com.rokiasamake.analyticsservice.statistics.entity;

import com.rokiasamake.analyticsservice.prediction.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "statistics")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class Statistics extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, unique = true)
    private UUID memberId;

    // CYCLE ANALYSIS

    private Double averageCycleLength;

    private Double averagePeriodLength;

    private Double cycleVariability;

    private Double cycleRegularityScore;

    private Integer shortestCycle;

    private Integer longestCycle;

    private Integer totalCycles;

    // SYMPTOM ANALYSIS

    private String mostFrequentSymptom;

    private Double averageSymptomIntensity;

    private Integer pelvicPainCount;

    private Integer bloatingCount;

    private Integer fatigueCount;

    private Integer acneCount;

    private Integer migraineCount;

    private Integer nauseaCount;

    private Integer spottingCount;

    private Integer backPainCount;

    private Integer breastPainCount;

    private Integer totalSymptoms;

    // EMOTION ANALYSIS

    private String dominantMood;

    private Integer happyDays;

    private Integer stressedDays;

    private Integer anxiousDays;

    private Integer sadDays;

    private Integer angryDays;

    private Integer tiredDays;

    private Integer totalEmotionEntries;

    // FOOD ANALYSIS

    private String dominantMealType;

    private Integer breakfastCount;

    private Integer lunchCount;

    private Integer dinnerCount;

    private Integer snackCount;

    private Integer totalMeals;

}
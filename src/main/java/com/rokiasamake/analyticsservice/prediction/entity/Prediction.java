package com.rokiasamake.analyticsservice.prediction.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "predictions")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class Prediction extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, unique = true)
    private UUID memberId;

    // Prédictions
    @Column(nullable = false)
    private LocalDate predictedPeriodStart;

    @Column(nullable = false)
    private LocalDate predictedPeriodEnd;

    @Column(nullable = false)
    private LocalDate predictedOvulationDate;

    @Column(nullable = false)
    private LocalDate fertileWindowStart;

    @Column(nullable = false)
    private LocalDate fertileWindowEnd;

    // Statistiques
    @Column(nullable = false)
    private Integer confidenceScore;

    @Column(nullable = false)
    private Double averageCycleLength;

    @Column(nullable = false)
    private Double cycleVariability;

}
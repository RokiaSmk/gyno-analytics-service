package com.rokiasamake.analyticsservice.nutrition.entity;

import com.rokiasamake.analyticsservice.nutrition.enums.FoodOrigin;
import com.rokiasamake.analyticsservice.prediction.entity.BaseEntity;
import com.rokiasamake.analyticsservice.nutrition.enums.FoodCategory;
import com.rokiasamake.analyticsservice.nutrition.enums.RecommendationLevel;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "food_knowledge")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FoodKnowledge extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Column(nullable = false, unique = true)
    private String foodName;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private FoodCategory category;

    private Integer glycemicIndex;

    @Column(nullable = false)
    private Boolean richInFiber;

    @Column(nullable = false)
    private Boolean richInProtein;

    @Column(nullable = false)
    private Boolean antiInflammatory;

    @Column(nullable = false)
    private Boolean recommendedForPcos;

    @Column(nullable = false)
    private Boolean recommendedForEndometriosis;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private RecommendationLevel recommendationLevel;

    @Column(columnDefinition = "TEXT")
    private String recommendation;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(
            name = "food_alternatives",
            joinColumns = @JoinColumn(name = "food_id")
    )
    @Column(name = "alternative")
    @Builder.Default
    private List<String> alternatives = new ArrayList<>();

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private FoodOrigin origin;

    @Column(columnDefinition = "TEXT")
    private String description;
}
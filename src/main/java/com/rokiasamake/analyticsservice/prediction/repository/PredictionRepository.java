package com.rokiasamake.analyticsservice.prediction.repository;

import com.rokiasamake.analyticsservice.prediction.entity.Prediction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface PredictionRepository extends JpaRepository<Prediction, UUID> {

    Optional<Prediction> findByMemberId(
            UUID memberId
    );

}
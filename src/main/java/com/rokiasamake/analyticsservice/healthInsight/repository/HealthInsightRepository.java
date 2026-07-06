package com.rokiasamake.analyticsservice.healthInsight.repository;

import com.rokiasamake.analyticsservice.healthInsight.entity.HealthInsight;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface HealthInsightRepository
        extends JpaRepository<HealthInsight, UUID> {

    Optional<HealthInsight> findByMemberId(
            UUID memberId
    );

}
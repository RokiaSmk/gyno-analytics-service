package com.rokiasamake.analyticsservice.statistics.repository;

import com.rokiasamake.analyticsservice.statistics.entity.Statistics;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface StatisticsRepository
        extends JpaRepository<Statistics, UUID> {

    Optional<Statistics> findByMemberId(
            UUID memberId
    );

}
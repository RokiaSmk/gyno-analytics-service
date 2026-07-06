package com.rokiasamake.analyticsservice.statistics.controller;

import com.rokiasamake.analyticsservice.prediction.dto.response.ApiResponse;
import com.rokiasamake.analyticsservice.security.CurrentUser;
import com.rokiasamake.analyticsservice.statistics.dto.response.StatisticsResponse;
import com.rokiasamake.analyticsservice.statistics.service.interfaces.StatisticsService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@Tag(
        name = "📊 Statistiques",
        description = """
                Analyse statistique des cycles,
                des symptômes, des émotions
                et des habitudes alimentaires.
                """
)
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/analytics/statistics")
@SecurityRequirement(name = "Bearer Authentication")
public class StatisticsController {

    private final StatisticsService service;

    private final CurrentUser currentUser;

    @PostMapping("/generate")
    public ApiResponse<StatisticsResponse> generateStatistics(
            HttpServletRequest request) {

        return ApiResponse.success(
                "Statistiques générées avec succès.",
                service.generateStatistics(
                        currentUser.getMemberId(request)
                )
        );

    }

    @GetMapping("/latest")
    public ApiResponse<StatisticsResponse> getLatestStatistics(
            HttpServletRequest request) {

        return ApiResponse.success(
                "Statistiques récupérées avec succès.",
                service.getLatestStatistics(
                        currentUser.getMemberId(request)
                )
        );

    }

}
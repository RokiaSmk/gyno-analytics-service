package com.rokiasamake.analyticsservice.healthInsight.controller;

import com.rokiasamake.analyticsservice.healthInsight.dto.response.HealthInsightResponse;
import com.rokiasamake.analyticsservice.healthInsight.service.interfaces.HealthInsightService;
import com.rokiasamake.analyticsservice.prediction.dto.response.ApiResponse;
import com.rokiasamake.analyticsservice.security.CurrentUser;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@Tag(
        name = "🧠 Health Insights",
        description = """
                Génération d'insights personnalisés
                à partir des prédictions,
                des statistiques et de l'analyse nutritionnelle.
                """
)
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/analytics/health-insights")
@SecurityRequirement(name = "Bearer Authentication")
public class HealthInsightController {

    private final HealthInsightService service;

    private final CurrentUser currentUser;

    @PostMapping("/generate")
    public ApiResponse<HealthInsightResponse> generateHealthInsight(
            HttpServletRequest request) {

        return ApiResponse.success(
                "Health Insight généré avec succès.",
                service.generateHealthInsight(
                        currentUser.getMemberId(request)
                )
        );

    }

    @GetMapping("/latest")
    public ApiResponse<HealthInsightResponse> getLatestHealthInsight(
            HttpServletRequest request) {

        return ApiResponse.success(
                "Health Insight récupéré avec succès.",
                service.getLatestHealthInsight(
                        currentUser.getMemberId(request)
                )
        );

    }

}
package com.rokiasamake.analyticsservice.prediction.controller;

import com.rokiasamake.analyticsservice.prediction.dto.response.ApiResponse;
import com.rokiasamake.analyticsservice.prediction.dto.response.PredictionResponse;
import com.rokiasamake.analyticsservice.prediction.service.interfaces.PredictionService;
import com.rokiasamake.analyticsservice.security.CurrentUser;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@Tag(
        name = "🧠 Prédictions",
        description = "Prédiction du prochain cycle, de l'ovulation et de la fenêtre fertile."
)
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/analytics/predictions")
@SecurityRequirement(name = "Bearer Authentication")
public class PredictionController {

    private final PredictionService service;
    private final CurrentUser currentUser;

    @PostMapping("/generate")
    public ApiResponse<PredictionResponse> generatePrediction(
            HttpServletRequest request) {

        return ApiResponse.success(
                "Prédiction générée avec succès.",
                service.generatePrediction(
                        currentUser.getMemberId(request)
                )
        );

    }

    @GetMapping("/latest")
    public ApiResponse<PredictionResponse> getLatestPrediction(
            HttpServletRequest request) {

        return ApiResponse.success(
                "Prédiction récupérée avec succès.",
                service.getLatestPrediction(
                        currentUser.getMemberId(request)
                )
        );

    }

}
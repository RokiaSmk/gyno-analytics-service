package com.rokiasamake.analyticsservice.prediction.exception;

import com.rokiasamake.analyticsservice.healthInsight.exception.HealthInsightNotFoundException;
import com.rokiasamake.analyticsservice.nutrition.exception.FoodKnowledgeNotFoundException;
import com.rokiasamake.analyticsservice.prediction.dto.response.ApiResponse;
import com.rokiasamake.analyticsservice.statistics.exception.StatisticsGenerationException;
import com.rokiasamake.analyticsservice.statistics.exception.StatisticsNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // Prediction

    @ExceptionHandler(PredictionNotFoundException.class)
    public ResponseEntity<ApiResponse<Void>> handlePredictionNotFound(
            PredictionNotFoundException ex) {

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(ApiResponse.error(ex.getMessage()));

    }

    @ExceptionHandler(NotEnoughCycleDataException.class)
    public ResponseEntity<ApiResponse<Void>> handleNotEnoughCycleData(
            NotEnoughCycleDataException ex) {

        return ResponseEntity.badRequest()
                .body(ApiResponse.error(ex.getMessage()));

    }

    // Statistics

    @ExceptionHandler(StatisticsNotFoundException.class)
    public ResponseEntity<ApiResponse<Void>> handleStatisticsNotFound(
            StatisticsNotFoundException ex) {

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(ApiResponse.error(ex.getMessage()));

    }

    @ExceptionHandler(StatisticsGenerationException.class)
    public ResponseEntity<ApiResponse<Void>> handleStatisticsGeneration(
            StatisticsGenerationException ex) {

        return ResponseEntity.badRequest()
                .body(ApiResponse.error(ex.getMessage()));

    }

    // Nutrition

    @ExceptionHandler(FoodKnowledgeNotFoundException.class)
    public ResponseEntity<ApiResponse<Void>> handleFoodKnowledgeNotFound(
            FoodKnowledgeNotFoundException ex) {

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(ApiResponse.error(ex.getMessage()));

    }

    // Health Insight

    @ExceptionHandler(HealthInsightNotFoundException.class)
    public ResponseEntity<ApiResponse<Void>> handleHealthInsightNotFound(
            HealthInsightNotFoundException ex) {

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(ApiResponse.error(ex.getMessage()));

    }

    // Validation

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Void>> handleValidation(
            MethodArgumentNotValidException ex) {

        String message = ex.getBindingResult()
                .getFieldErrors()
                .getFirst()
                .getDefaultMessage();

        return ResponseEntity.badRequest()
                .body(ApiResponse.error(message));

    }

    // Exception générale

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Void>> handleException(
            Exception ex) {

        ex.printStackTrace();   // 👈 AJOUTE CETTE LIGNE

        return ResponseEntity.internalServerError()
                .body(ApiResponse.error(
                        ex.getClass().getSimpleName() + " : " + ex.getMessage()
                ));

    }

}
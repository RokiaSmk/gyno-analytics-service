package com.rokiasamake.analyticsservice.nutrition.exception;

public class FoodKnowledgeNotFoundException
        extends RuntimeException {

    public FoodKnowledgeNotFoundException(
            String message
    ) {
        super(message);
    }

}
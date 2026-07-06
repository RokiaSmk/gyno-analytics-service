package com.rokiasamake.analyticsservice.statistics.exception;

public class StatisticsNotFoundException
        extends RuntimeException {

    public StatisticsNotFoundException(
            String message
    ) {
        super(message);
    }

}
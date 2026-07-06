package com.rokiasamake.analyticsservice.client.response;

public record ApiResponse<T>(

        boolean success,

        String message,

        T data

) {
}
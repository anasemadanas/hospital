package com.company.hospital.api.responses;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.time.Instant;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ApiResponse<T>(
        boolean success,
        String code,
        String message,
        T data,
        String path,
        Instant timestamp,
        List<ErrorDetail> errors
) {

    public static <T> ApiResponse<T> success(T data) {
        return new ApiResponse<>(true, "SUCCESS", "Request completed successfully.", data, null, Instant.now(), null);
    }

    public static <T> ApiResponse<T> success(String message, T data) {
        return new ApiResponse<>(true, "SUCCESS", message, data, null, Instant.now(), null);
    }

    public static ApiResponse<Void> failure(String code, String message, String path, List<ErrorDetail> errors) {
        return new ApiResponse<>(false, code, message, null, path, Instant.now(), errors);
    }
}


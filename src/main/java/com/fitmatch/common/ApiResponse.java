package com.fitmatch.common;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter @AllArgsConstructor @NoArgsConstructor
public class ApiResponse<T> {
    private boolean success;
    private T data;
    private ApiError error;

    public static <T> ApiResponse<T> ok(T data){ return new ApiResponse<>(true, data, null); }
    public static <T> ApiResponse<T> fail(String code, String message){ return new ApiResponse<>(false, null, new ApiError(code, message)); }

    @Getter @AllArgsConstructor
    public static class ApiError {
        private String code;
        private String message;
    }
}

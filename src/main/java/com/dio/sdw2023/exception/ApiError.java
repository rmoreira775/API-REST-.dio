package com.dio.sdw2023.exception;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.time.OffsetDateTime;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiError {
    public OffsetDateTime timestamp;
    public String path;
    public int status;
    public String error;
    public String message;
    public List<String> details;

    public ApiError(OffsetDateTime timestamp, String path, int status, String error, String message, List<String> details) {
        this.timestamp = timestamp;
        this.path = path;
        this.status = status;
        this.error = error;
        this.message = message;
        this.details = details;
    }
}

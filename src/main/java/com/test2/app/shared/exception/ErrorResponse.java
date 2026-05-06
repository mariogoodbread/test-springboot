package com.test2.app.shared.exception;



public record ErrorResponse(
        int status,
        String message
) {}

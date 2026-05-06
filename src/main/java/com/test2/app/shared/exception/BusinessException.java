package com.test2.app.shared.exception;

import lombok.Getter;

@Getter
public class BusinessException extends RuntimeException {
    private final String code;
    private final Boolean userVisible;

    public BusinessException(String code, String message,  Boolean userVisible) {
        super(message);
        this.code = code;

        this.userVisible = userVisible;
    }

    @Override
    public String toString() {
        return "BusinessException: " + this.code + " "+super.getMessage();
    }
}

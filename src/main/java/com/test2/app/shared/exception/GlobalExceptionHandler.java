package com.test2.app.shared.exception;

import io.swagger.v3.oas.annotations.Hidden;
import jakarta.persistence.EntityNotFoundException;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.net.URI;

import static org.springframework.http.HttpStatus.*;

@RestControllerAdvice
@Slf4j
@Hidden
public class GlobalExceptionHandler {

    @ExceptionHandler(EntityNotFoundException.class)
    public ProblemDetail handleNotFound(EntityNotFoundException ex,
                                        HttpServletRequest request) {

        ProblemDetail problem = ProblemDetail.forStatus(NOT_FOUND);

        problem.setTitle("Resource not found");
        problem.setDetail(ex.getMessage());
        problem.setInstance(URI.create(request.getRequestURI()));

        log.warn("EntityNotFoundException: {}", ex.getMessage());

        return problem;
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail handleValidation(MethodArgumentNotValidException ex,
                                          HttpServletRequest request) {

        String msg = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(e -> e.getField() + ": " + e.getDefaultMessage())
                .findFirst()
                .orElse("Validation error");

        log.error("Validation error: {}", msg, ex);

        ProblemDetail problem = ProblemDetail.forStatus(BAD_REQUEST);

        problem.setTitle("Validation error");
        problem.setDetail(msg);
        problem.setInstance(URI.create(request.getRequestURI()));

        return problem;
    }

    @ExceptionHandler(BusinessException.class)
    public ProblemDetail handleBusiness(BusinessException ex,
                                        HttpServletRequest request) {
        log.error("Business exception: {}", ex.toString(), ex);

        ProblemDetail problem = ProblemDetail.forStatus(UNPROCESSABLE_ENTITY);

        problem.setTitle("BusinessException");
        problem.setDetail(ex.getMessage());
        problem.setInstance(URI.create(request.getRequestURI()));

        problem.setProperty("errorCode", ex.getCode());
        problem.setProperty("userVisible", ex.getUserVisible());


        return problem;
    }

    @ExceptionHandler(Exception.class)
    public ProblemDetail handleGeneric(Exception ex,
                                       HttpServletRequest request) {

        log.error("Unexpected error", ex);

        ProblemDetail problem = ProblemDetail.forStatus(INTERNAL_SERVER_ERROR);

        problem.setTitle("Internal Server Error");
        problem.setDetail("Unexpected error occurred");
        problem.setInstance(URI.create(request.getRequestURI()));

        return problem;
    }
}
package com.ej.ruleengine.exception;

import com.ej.ruleengine.dto.APIMessageResponse;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RuleNotFoundException.class)
    public APIMessageResponse handleRuleNotFound(RuleNotFoundException ex) {
        return new APIMessageResponse(false, ex.getMessage());
    }
}

package com.ej.ruleengine.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class APIMessageResponse {
    private boolean success;
    private String message;
}

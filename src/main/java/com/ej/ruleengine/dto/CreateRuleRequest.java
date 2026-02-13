package com.ej.ruleengine.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CreateRuleRequest {
    @JsonProperty("isActive")
    private boolean active;
    private String ruleName;
}

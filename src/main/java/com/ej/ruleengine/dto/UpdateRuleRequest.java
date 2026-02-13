package com.ej.ruleengine.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class UpdateRuleRequest {
    private String ruleId;
    private String ruleName;
    @JsonProperty("isActive")
    private boolean active;
    @JsonProperty("isApproved")
    private boolean approved;
    @JsonProperty("isDeleted")
    private boolean deleted;
}

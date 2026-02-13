package com.ej.ruleengine.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;


@Document(collection = "ruleinsights")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RuleEntity {
    @Id
    private String ruleId;
    private String ruleName;
    @JsonProperty("isActive")
    private boolean active;
    @JsonProperty("isApproved")
    private boolean approved;
    @JsonProperty("isDeleted")
    private boolean deleted;
}

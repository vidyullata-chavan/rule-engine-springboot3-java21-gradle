package com.ej.ruleengine.repo;

import com.ej.ruleengine.dto.RuleEntity;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface RuleRepository extends MongoRepository<RuleEntity, String> {
}

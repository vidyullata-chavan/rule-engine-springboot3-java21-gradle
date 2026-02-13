package com.ej.ruleengine.service;

import com.ej.ruleengine.dto.APIMessageResponse;
import com.ej.ruleengine.dto.CreateRuleRequest;
import com.ej.ruleengine.dto.RuleEntity;
import com.ej.ruleengine.dto.UpdateRuleRequest;
import com.ej.ruleengine.exception.RuleNotFoundException;
import com.ej.ruleengine.repo.RuleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class RuleService {


    @Autowired
    private RuleRepository ruleRepository;

    public void createInitialRules() {
        List<RuleEntity> rules = List.of(
                new RuleEntity(null, "Rule Name 01", true, true, false),
                new RuleEntity(null, "Rule Name 02", false, false, false)
        );
        ruleRepository.saveAll(rules);
    }

    public List<RuleEntity> getAllRules() {
//        createInitialRules();
        List<RuleEntity> ruleList = ruleRepository.findAll();
        return ruleList;
    }

    public List<RuleEntity> getRuleById(String id) {
        List<RuleEntity> ruleList = new ArrayList<>();
        Optional<RuleEntity> ruleById = ruleRepository.findById(id);
        ruleById.ifPresent(ruleList::add);
        return ruleList;
    }

    public APIMessageResponse deleteRuleById(String id) {
        if (ruleRepository.existsById(id)) {
            ruleRepository.deleteById(id);
            return new APIMessageResponse(true, "Rule with ID " + id + " deleted successfully.");
        } else {
            throw new RuleNotFoundException("Rule with ID: " + id + " not found.");
        }
    }

    public APIMessageResponse createNewRule(CreateRuleRequest req) {
        RuleEntity newEntity = new RuleEntity();
        newEntity.setRuleName(req.getRuleName());
        newEntity.setActive(req.isActive());
        newEntity.setApproved(false);
        newEntity.setDeleted(false);

        ruleRepository.save(newEntity);

        return new APIMessageResponse(true, "New rule created successfully.");
    }

    public APIMessageResponse updateRule(UpdateRuleRequest req) {
        Optional<RuleEntity> optionalEntity = ruleRepository.findById(req.getRuleId());

        if (optionalEntity.isPresent()) {
            RuleEntity entity = optionalEntity.get();
            entity.setRuleName(req.getRuleName());
            entity.setApproved(req.isApproved());
            entity.setActive(req.isActive());
            entity.setDeleted(req.isDeleted());
            ruleRepository.save(entity);
            return new APIMessageResponse(true, "Rule updated successfully.");
        } else {
            throw new RuleNotFoundException("Failed to update the rule. Rule not found.");
        }
    }

}

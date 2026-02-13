package com.ej.ruleengine.controller;

import com.ej.ruleengine.dto.APIMessageResponse;
import com.ej.ruleengine.dto.CreateRuleRequest;
import com.ej.ruleengine.dto.RuleEntity;
import com.ej.ruleengine.dto.UpdateRuleRequest;
import com.ej.ruleengine.repo.RuleRepository;
import com.ej.ruleengine.service.RuleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.ej.ruleengine.constants.ApiPaths.*;


@RestController
@CrossOrigin(origins = "http://localhost:4200/")
public class RulesController {

    @Autowired
    private RuleService ruleService;

    @Autowired
    private RuleRepository ruleRepository;

    @GetMapping(GET_ALL_RULES)
    public List<RuleEntity> getAllRules() {
        List<RuleEntity> ruleList = ruleService.getAllRules();
        return ruleList;
    }

    @GetMapping(GET_RULE_BY_ID)
    public List<RuleEntity> getRuleById(@RequestParam String id) {
        List<RuleEntity> ruleList = ruleService.getRuleById(id);
        return ruleList;
    }

    @DeleteMapping(DELETE_RULE_BY_ID)
    public APIMessageResponse deleteRuleById(@RequestParam String id) {
        return ruleService.deleteRuleById(id);
    }

    @PostMapping(CREATE_NEW_RULE)
    public APIMessageResponse createNewRule(@RequestBody CreateRuleRequest payload) {
        return ruleService.createNewRule(payload);
    }

    @PutMapping(UPDATE_RULE)
    public APIMessageResponse updateRule(@RequestBody UpdateRuleRequest payload) {
        return ruleService.updateRule(payload);
    }
}

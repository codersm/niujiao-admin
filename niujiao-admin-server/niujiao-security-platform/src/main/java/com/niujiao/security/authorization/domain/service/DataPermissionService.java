package com.niujiao.security.authorization.domain.service;

import com.niujiao.security.authorization.domain.model.datarule.DataRule;
import com.niujiao.security.authorization.domain.model.datarule.DataRuleGroup;
import com.niujiao.security.authorization.domain.model.datarule.DataRuleGroupMapping;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * DataPermissionService Domain Service
 * Manages data permission rules and their combinations.
 * Implements the AND logic for rule groups as specified in the design.
 */
@Service
public class DataPermissionService {
    
    /**
     * Create a data rule group
     */
    public DataRuleGroup createRuleGroup(String name, String description) {
        DataRuleGroup group = new DataRuleGroup();
        group.setName(name);
        group.setDescription(description);
        group.setEnabled(true);
        return group;
    }
    
    /**
     * Add rules to a rule group
     * Rules within the same group are combined using AND logic
     */
    public void addRulesToGroup(DataRuleGroup group, Set<DataRule> rules) {
        if (group.getRuleMappings() == null) {
            group.setRuleMappings(new HashSet<>());
        }
        
        for (DataRule rule : rules) {
            DataRuleGroupMapping mapping = new DataRuleGroupMapping();
            mapping.setGroupId(group.getId());
            mapping.setRuleId(rule.getId());
            group.getRuleMappings().add(mapping);
        }
    }
    
    /**
     * Remove rules from a rule group
     */
    public void removeRulesFromGroup(DataRuleGroup group, Set<DataRule> rules) {
        if (group.getRuleMappings() == null) {
            return;
        }
        
        Set<Long> ruleIdsToRemove = rules.stream()
            .map(DataRule::getId)
            .collect(Collectors.toSet());
        
        group.getRuleMappings().removeIf(mapping -> 
            ruleIdsToRemove.contains(mapping.getRuleId()));
    }
    
    /**
     * Get all rules in a group
     */
    public Set<DataRule> getRulesInGroup(DataRuleGroup group, Set<DataRule> allRules) {
        if (group.getRuleMappings() == null) {
            return new HashSet<>();
        }
        
        Set<Long> ruleIds = group.getRuleMappings().stream()
            .map(DataRuleGroupMapping::getRuleId)
            .collect(Collectors.toSet());
        
        return allRules.stream()
            .filter(rule -> ruleIds.contains(rule.getId()))
            .collect(Collectors.toSet());
    }
    
    /**
     * Generate SQL WHERE clause for a rule group
     * Rules are combined using AND logic as per design specification
     */
    public String generateWhereClause(DataRuleGroup group, Set<DataRule> allRules) {
        Set<DataRule> rules = getRulesInGroup(group, allRules);
        
        if (rules.isEmpty()) {
            return "";
        }
        
        StringBuilder whereClause = new StringBuilder();
        boolean first = true;
        
        for (DataRule rule : rules) {
            if (!rule.getEnabled()) {
                continue;
            }
            
            if (!first) {
                whereClause.append(" AND ");
            }
            
            whereClause.append("(").append(rule.getScopeValue()).append(")");
            first = false;
        }
        
        return whereClause.toString();
    }
    
    /**
     * Validate data rule configuration
     */
    public boolean isValidDataRule(DataRule rule) {
        return rule != null 
            && rule.getName() != null && !rule.getName().trim().isEmpty()
            && rule.getScopeFieldName() != null && !rule.getScopeFieldName().trim().isEmpty()
            && rule.getScopeValue() != null && !rule.getScopeValue().trim().isEmpty();
    }
    
    /**
     * Validate rule group configuration
     */
    public boolean isValidRuleGroup(DataRuleGroup group) {
        return group != null 
            && group.getName() != null && !group.getName().trim().isEmpty();
    }
    
    /**
     * Check if a rule group has any active rules
     */
    public boolean hasActiveRules(DataRuleGroup group, Set<DataRule> allRules) {
        Set<DataRule> rules = getRulesInGroup(group, allRules);
        return rules.stream().anyMatch(DataRule::getEnabled);
    }
}

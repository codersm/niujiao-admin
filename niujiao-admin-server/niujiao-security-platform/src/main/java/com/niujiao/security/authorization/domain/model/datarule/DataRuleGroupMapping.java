package com.niujiao.security.authorization.domain.model.datarule;

import java.util.Objects;

/**
 * DataRuleGroupMapping Entity
 * Represents the mapping relationship between DataRuleGroup and DataRule.
 * This entity is part of the DataRuleGroup aggregate.
 */
public class DataRuleGroupMapping {
    
    private Long groupId;
    private Long ruleId;
    
    // Constructors
    public DataRuleGroupMapping() {}
    
    public DataRuleGroupMapping(Long groupId, Long ruleId) {
        this.groupId = groupId;
        this.ruleId = ruleId;
    }
    
    // Getters and Setters
    public Long getGroupId() {
        return groupId;
    }
    
    public void setGroupId(Long groupId) {
        this.groupId = groupId;
    }
    
    public Long getRuleId() {
        return ruleId;
    }
    
    public void setRuleId(Long ruleId) {
        this.ruleId = ruleId;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        DataRuleGroupMapping that = (DataRuleGroupMapping) o;
        return Objects.equals(groupId, that.groupId) && Objects.equals(ruleId, that.ruleId);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(groupId, ruleId);
    }
    
    @Override
    public String toString() {
        return "DataRuleGroupMapping{" +
                "groupId=" + groupId +
                ", ruleId=" + ruleId +
                '}';
    }
}

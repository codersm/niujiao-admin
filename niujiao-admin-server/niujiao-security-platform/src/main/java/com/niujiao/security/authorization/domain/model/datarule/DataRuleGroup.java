package com.niujiao.security.authorization.domain.model.datarule;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.Set;
import java.util.HashSet;

/**
 * DataRuleGroup Aggregate Root
 * Represents a group of data permission rules that work together.
 * Rules within the same group use AND logic for combination.
 */
public class DataRuleGroup {
    
    private Long id;
    private String name;
    private String description;
    private Boolean enabled;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    
    // 关联的数据权限规则
    private Set<DataRuleGroupMapping> ruleMappings = new HashSet<>();
    
    // Constructors
    public DataRuleGroup() {}
    
    public DataRuleGroup(String name, String description) {
        this.name = name;
        this.description = description;
        this.enabled = true;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public Boolean getEnabled() {
        return enabled;
    }
    
    public void setEnabled(Boolean enabled) {
        this.enabled = enabled;
    }
    
    public LocalDateTime getCreateTime() {
        return createTime;
    }
    
    public void setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
    }
    
    public LocalDateTime getUpdateTime() {
        return updateTime;
    }
    
    public void setUpdateTime(LocalDateTime updateTime) {
        this.updateTime = updateTime;
    }
    
    public Set<DataRuleGroupMapping> getRuleMappings() {
        return ruleMappings;
    }
    
    public void setRuleMappings(Set<DataRuleGroupMapping> ruleMappings) {
        this.ruleMappings = ruleMappings;
    }
    
    // Business methods
    public boolean isEnabled() {
        return Boolean.TRUE.equals(enabled);
    }
    
    public void enable() {
        this.enabled = true;
    }
    
    public void disable() {
        this.enabled = false;
    }
    
    public void addRuleMapping(DataRuleGroupMapping mapping) {
        if (mapping != null) {
            this.ruleMappings.add(mapping);
        }
    }
    
    public void removeRuleMapping(DataRuleGroupMapping mapping) {
        if (mapping != null) {
            this.ruleMappings.remove(mapping);
        }
    }
    
    public boolean hasRules() {
        return ruleMappings != null && !ruleMappings.isEmpty();
    }
    
    public boolean isValid() {
        return name != null && !name.trim().isEmpty() && hasRules();
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        DataRuleGroup that = (DataRuleGroup) o;
        return Objects.equals(id, that.id);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
    
    @Override
    public String toString() {
        return "DataRuleGroup{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", enabled=" + enabled +
                ", ruleCount=" + (ruleMappings != null ? ruleMappings.size() : 0) +
                '}';
    }
    
    /**
     * 添加数据规则到组中
     */
    public void addRule(DataRule rule) {
        if (rule != null && rule.getId() != null) {
            DataRuleGroupMapping mapping = new DataRuleGroupMapping(this.id, rule.getId());
            this.addRuleMapping(mapping);
        }
    }
    
    /**
     * 从组中移除数据规则
     */
    public void removeRule(Long ruleId) {
        if (ruleId != null) {
            this.ruleMappings.removeIf(mapping -> 
                Objects.equals(mapping.getRuleId(), ruleId));
        }
    }
}

package com.niujiao.security.authorization.application.dto;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 数据规则组查询DTO
 * 专门用于查询场景，与领域对象解耦
 */
public class DataRuleGroupDTO {
    private Long id;
    private String name;
    private String description;
    private Boolean enabled;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private List<DataRuleDTO> rules;
    private Integer ruleCount;
    
    // 构造函数
    public DataRuleGroupDTO() {}
    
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
    
    public List<DataRuleDTO> getRules() {
        return rules;
    }
    
    public void setRules(List<DataRuleDTO> rules) {
        this.rules = rules;
    }
    
    public Integer getRuleCount() {
        return ruleCount;
    }
    
    public void setRuleCount(Integer ruleCount) {
        this.ruleCount = ruleCount;
    }
}
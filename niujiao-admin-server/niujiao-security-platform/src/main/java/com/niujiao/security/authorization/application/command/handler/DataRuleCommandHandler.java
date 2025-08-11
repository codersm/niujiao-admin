package com.niujiao.security.authorization.application.command.handler;

import com.niujiao.security.authorization.application.command.*;
import com.niujiao.security.authorization.domain.model.datarule.DataRule;
import com.niujiao.security.authorization.domain.model.datarule.DataRuleGroup;
import com.niujiao.security.authorization.domain.repository.DataRuleRepository;
import com.niujiao.security.authorization.domain.repository.DataRuleGroupRepository;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

/**
 * 数据规则命令处理器
 */
@Component
@Transactional
public class DataRuleCommandHandler {
    
    private final DataRuleRepository dataRuleRepository;
    private final DataRuleGroupRepository dataRuleGroupRepository;
    
    public DataRuleCommandHandler(DataRuleRepository dataRuleRepository, DataRuleGroupRepository dataRuleGroupRepository) {
        this.dataRuleRepository = dataRuleRepository;
        this.dataRuleGroupRepository = dataRuleGroupRepository;
    }
    
    /**
     * 处理创建数据规则
     */
    public Long handle(CreateDataRuleCommand command) {
        DataRule dataRule = new DataRule();
        dataRuleRepository.save(dataRule);
        return dataRule.getId();
    }
    
    /**
     * 处理更新数据规则
     */
    public void handle(UpdateDataRuleCommand command) {
        DataRule dataRule = dataRuleRepository.findById(command.getRuleId())
            .orElseThrow(() -> new IllegalArgumentException("数据规则不存在"));
        
        // dataRule.update(
        //     command.getRuleName(),
        //     command.getDescription(),
        //     command.getRuleExpression(),
        //     command.getEnabled()
        // );
        
        dataRuleRepository.save(dataRule);
    }
    
    /**
     * 处理删除数据规则
     */
    public void handle(DeleteDataRuleCommand command) {
        DataRule dataRule = dataRuleRepository.findById(command.getRuleId())
            .orElseThrow(() -> new IllegalArgumentException("数据规则不存在"));
        
        // if (!dataRule.canBeDeleted()) {
        //     throw new IllegalStateException("该数据规则不能被删除");
        // }
        
        dataRuleRepository.deleteById(dataRule.getId());
    }
    
    /**
     * 处理创建数据规则组
     */
    public Long handle(CreateDataRuleGroupCommand command) {
        DataRuleGroup group = new DataRuleGroup();
        group.setName(command.getName());
        group.setDescription(command.getDescription());
        group.setEnabled(command.getEnabled());
        dataRuleGroupRepository.save(group);
        return group.getId();
    }
    
    /**
     * 处理向规则组添加规则
     */
    public void handle(AddRuleToGroupCommand command) {
        DataRuleGroup group = dataRuleGroupRepository.findById(command.getGroupId())
            .orElseThrow(() -> new IllegalArgumentException("数据规则组不存在"));
        DataRule rule = dataRuleRepository.findById(command.getRuleId())
            .orElseThrow(() -> new IllegalArgumentException("数据规则不存在"));
        group.addRule(rule);
        dataRuleGroupRepository.save(group);
    }
    
    /**
     * 处理从规则组移除规则
     */
    public void handle(RemoveRuleFromGroupCommand command) {
        DataRuleGroup group = dataRuleGroupRepository.findById(command.getGroupId())
            .orElseThrow(() -> new IllegalArgumentException("数据规则组不存在"));
        group.removeRule(command.getRuleId());
        dataRuleGroupRepository.save(group);
    }
}
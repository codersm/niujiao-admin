package com.niujiao.security.authorization.application.query.handler;

import com.niujiao.security.authorization.application.dto.DataRuleDTO;
import com.niujiao.security.authorization.application.dto.DataRuleGroupDTO;
import com.niujiao.security.authorization.application.query.GetDataRuleByIdQuery;
import com.niujiao.security.authorization.application.query.GetDataRuleGroupByIdQuery;
import com.niujiao.security.authorization.application.query.GetDataRuleGroupsQuery;
import com.niujiao.security.authorization.application.query.GetDataRulesQuery;
import com.niujiao.security.authorization.application.query.repository.DataRuleQueryRepository;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

/**
 * 数据规则查询处理器
 */
@Component
@Transactional(readOnly = true)
public class DataRuleQueryHandler {
    
    private final DataRuleQueryRepository dataRuleQueryRepository;
    
    // 假设需要DataRuleGroupQueryRepository，如果有的话
    // private final DataRuleGroupQueryRepository dataRuleGroupQueryRepository;
    
    public DataRuleQueryHandler(DataRuleQueryRepository dataRuleQueryRepository /*, DataRuleGroupQueryRepository dataRuleGroupQueryRepository */) {
        this.dataRuleQueryRepository = dataRuleQueryRepository;
        // this.dataRuleGroupQueryRepository = dataRuleGroupQueryRepository;
    }
    
    /**
     * 处理分页查询数据规则
     */
    public Page<DataRuleDTO> handle(GetDataRulesQuery query) {
        return dataRuleQueryRepository.findDataRules(
            query.getPageable(), 
            query.getKeyword(), 
            query.getModule()
        );
    }
    
    /**
     * 处理根据ID查询数据规则
     */
    public Optional<DataRuleDTO> handle(GetDataRuleByIdQuery query) {
        return dataRuleQueryRepository.findById(query.getRuleId());
    }
    
    /**
     * 处理查询数据规则组列表
     */
    public Page<DataRuleGroupDTO> handle(GetDataRuleGroupsQuery query) {
        return dataRuleQueryRepository.findDataRuleGroups(query.getPageable());  // 假设repository有此方法
    }
    
    /**
     * 处理根据ID查询数据规则组
     */
    public Optional<DataRuleGroupDTO> handle(GetDataRuleGroupByIdQuery query) {
        return dataRuleQueryRepository.findGroupById(query.getId());  // 假设repository有此方法
    }
}
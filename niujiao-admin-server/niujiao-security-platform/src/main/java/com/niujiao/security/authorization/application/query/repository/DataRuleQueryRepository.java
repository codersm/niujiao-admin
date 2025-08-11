package com.niujiao.security.authorization.application.query.repository;

import com.niujiao.security.authorization.application.dto.DataRuleDTO;
import com.niujiao.security.authorization.application.dto.DataRuleGroupDTO;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

/**
 * 数据规则查询仓储接口
 */
public interface DataRuleQueryRepository {
    
    /**
     * 分页查询数据规则
     */
    Page<DataRuleDTO> findDataRules(Pageable pageable, String keyword, String module);
    
    /**
     * 根据ID查询数据规则
     */
    Optional<DataRuleDTO> findById(Long ruleId);

	Page<DataRuleGroupDTO> findDataRuleGroups(Pageable pageable);

    Optional<DataRuleGroupDTO> findGroupById(Long id);
}
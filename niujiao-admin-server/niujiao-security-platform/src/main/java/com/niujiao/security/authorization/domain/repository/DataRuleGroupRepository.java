package com.niujiao.security.authorization.domain.repository;

import com.niujiao.security.authorization.domain.model.datarule.DataRuleGroup;
import java.util.Optional;
import java.util.Set;

public interface DataRuleGroupRepository {
    void save(DataRuleGroup dataRuleGroup);
    Optional<DataRuleGroup> findById(Long id);
    Set<DataRuleGroup> findAll();
    void deleteById(Long id);
}
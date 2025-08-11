package com.niujiao.security.authorization.domain.repository;

import com.niujiao.security.authorization.domain.model.datarule.DataRule;
import java.util.Optional;
import java.util.Set;

public interface DataRuleRepository {
    void save(DataRule dataRule);
    Optional<DataRule> findById(Long id);
    Set<DataRule> findAll();
    void deleteById(Long id);
}
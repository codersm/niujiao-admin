package com.niujiao.security.authentication.domain.repository;

import com.niujiao.security.authentication.domain.model.AccountStatus;

import java.util.Optional;

public interface AccountStatusRepository {

    Optional<AccountStatus> findByUserId(Long userId);

    AccountStatus save(AccountStatus status);
}
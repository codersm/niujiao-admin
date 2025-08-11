package com.niujiao.security.iam.domain.exception;

public class UserAlreadyExistsException extends RuntimeException {
    public UserAlreadyExistsException(String field, String value) {
        super(String.format("%s已存在: %s", field, value));
    }
}
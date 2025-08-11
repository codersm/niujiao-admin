package com.niujiao.security.iam.application.query;

import org.springframework.data.domain.Pageable;

/**
 * 分页查询用户列表查询
 */
public class GetUsersQuery {
    private Pageable pageable;
    private String keyword;
    
    public GetUsersQuery() {}
    
    public GetUsersQuery(Pageable pageable, String keyword) {
        this.pageable = pageable;
        this.keyword = keyword;
    }
    
    // Getters and Setters
    public Pageable getPageable() {
        return pageable;
    }
    
    public void setPageable(Pageable pageable) {
        this.pageable = pageable;
    }
    
    public String getKeyword() {
        return keyword;
    }
    
    public void setKeyword(String keyword) {
        this.keyword = keyword;
    }
}
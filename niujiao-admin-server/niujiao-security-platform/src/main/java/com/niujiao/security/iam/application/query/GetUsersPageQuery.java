package com.niujiao.security.iam.application.query;

/**
 * 分页查询用户
 */
public class GetUsersPageQuery {
    private final int pageNumber;
    private final int pageSize;
    private final String keyword;
    private final Boolean enabled;
    
    public GetUsersPageQuery(int pageNumber, int pageSize) {
        this(pageNumber, pageSize, null, null);
    }
    
    public GetUsersPageQuery(int pageNumber, int pageSize, String keyword, Boolean enabled) {
        this.pageNumber = pageNumber;
        this.pageSize = pageSize;
        this.keyword = keyword;
        this.enabled = enabled;
    }
    
    public int getPageNumber() {
        return pageNumber;
    }
    
    public int getPageSize() {
        return pageSize;
    }
    
    public String getKeyword() {
        return keyword;
    }
    
    public Boolean getEnabled() {
        return enabled;
    }
}
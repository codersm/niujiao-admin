package com.niujiao.security.authorization.web.dto;

import java.util.List;

/**
 * 权限树响应
 */
public class PermissionTreeResponse {
    private List<PermissionCodeResponse> tree;
    
    public PermissionTreeResponse() {
        this.tree = List.of();
    }
    
    public PermissionTreeResponse(List<PermissionCodeResponse> tree) {
        this.tree = tree;
    }
    
    public List<PermissionCodeResponse> getTree() {
        return tree;
    }
    
    public void setTree(List<PermissionCodeResponse> tree) {
        this.tree = tree;
    }
}
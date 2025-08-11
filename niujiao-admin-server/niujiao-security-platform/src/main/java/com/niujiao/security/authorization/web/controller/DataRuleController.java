package com.niujiao.security.authorization.web.controller;

import com.niujiao.security.authorization.application.command.*;
import com.niujiao.security.authorization.application.command.handler.DataRuleCommandHandler;
import com.niujiao.security.authorization.application.query.*;
import com.niujiao.security.authorization.application.query.handler.DataRuleQueryHandler;
import com.niujiao.security.authorization.application.dto.DataRuleDTO;
import com.niujiao.security.authorization.application.dto.DataRuleGroupDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

/**
 * 数据规则管理控制器
 * 提供数据权限规则管理相关的REST API接口
 * 符合CQRS架构，严格分离命令和查询操作
 */
@RestController
@RequestMapping("/api/v1/data-rules")
@CrossOrigin(origins = "*")
public class DataRuleController {
    
    private final DataRuleCommandHandler commandHandler;
    private final DataRuleQueryHandler queryHandler;
    
    public DataRuleController(DataRuleCommandHandler commandHandler, DataRuleQueryHandler queryHandler) {
        this.commandHandler = commandHandler;
        this.queryHandler = queryHandler;
    }
    
    // ========== 数据规则命令操作 ==========
    
    /**
     * 创建数据规则
     */
    @PostMapping
    public ResponseEntity<Long> createDataRule(@RequestBody CreateDataRuleCommand command) {
        Long ruleId = commandHandler.handle(command);
        return ResponseEntity.ok(ruleId);
    }
    
    /**
     * 更新数据规则
     */
    @PutMapping("/{id}")
    public ResponseEntity<Void> updateDataRule(@RequestBody UpdateDataRuleCommand command) {
        commandHandler.handle(command);
        return ResponseEntity.ok().build();
    }
    
    /**
     * 删除数据规则
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDataRule(@PathVariable Long id) {
        DeleteDataRuleCommand command = new DeleteDataRuleCommand(id);
        commandHandler.handle(command);
        return ResponseEntity.noContent().build();
    }
    
    // ========== 数据规则组命令操作 ==========
    
    /**
     * 创建数据规则组
     */
    @PostMapping("/groups")
    public ResponseEntity<Long> createDataRuleGroup(@RequestBody CreateDataRuleGroupCommand command) {
        Long groupId = commandHandler.handle(command);
        return ResponseEntity.ok(groupId);
    }
    
    /**
     * 向规则组添加规则
     */
    @PostMapping("/groups/{groupId}/rules/{ruleId}")
    public ResponseEntity<Void> addRuleToGroup(@PathVariable Long groupId, @PathVariable Long ruleId) {
        AddRuleToGroupCommand command = new AddRuleToGroupCommand(groupId, ruleId);
        commandHandler.handle(command);
        return ResponseEntity.ok().build();
    }
    
    /**
     * 从规则组移除规则
     */
    @DeleteMapping("/groups/{groupId}/rules/{ruleId}")
    public ResponseEntity<Void> removeRuleFromGroup(@PathVariable Long groupId, @PathVariable Long ruleId) {
        RemoveRuleFromGroupCommand command = new RemoveRuleFromGroupCommand(groupId, ruleId);
        commandHandler.handle(command);
        return ResponseEntity.ok().build();
    }
    
    // ========== 查询操作 ==========
    
    /**
     * 分页查询数据规则列表
     */
    @GetMapping
    public ResponseEntity<Page<DataRuleDTO>> getDataRules(Pageable pageable,
                                                         @RequestParam(required = false) String keyword,
                                                         @RequestParam(required = false) String module) {
        GetDataRulesQuery query = new GetDataRulesQuery(pageable, keyword, module);
        Page<DataRuleDTO> rules = queryHandler.handle(query);
        return ResponseEntity.ok(rules);
    }
    
    /**
     * 根据ID查询数据规则
     */
    @GetMapping("/{id}")
    public ResponseEntity<DataRuleDTO> getDataRuleById(@PathVariable Long id) {
        GetDataRuleByIdQuery query = new GetDataRuleByIdQuery(id);
        Optional<DataRuleDTO> rule = queryHandler.handle(query);
        return rule.map(ResponseEntity::ok)
                  .orElse(ResponseEntity.notFound().build());
    }
    
    /**
     * 查询数据规则组列表
     */
    @GetMapping("/groups")
    public ResponseEntity<Page<DataRuleGroupDTO>> getDataRuleGroups(Pageable pageable) {
        GetDataRuleGroupsQuery query = new GetDataRuleGroupsQuery(pageable);
        Page<DataRuleGroupDTO> groups = queryHandler.handle(query);
        return ResponseEntity.ok(groups);
    }
    
    /**
     * 根据ID查询数据规则组
     */
    @GetMapping("/groups/{id}")
    public ResponseEntity<DataRuleGroupDTO> getDataRuleGroupById(@PathVariable Long id) {
        GetDataRuleGroupByIdQuery query = new GetDataRuleGroupByIdQuery(id);
        Optional<DataRuleGroupDTO> group = queryHandler.handle(query);
        return group.map(ResponseEntity::ok)
                   .orElse(ResponseEntity.notFound().build());
    }
}
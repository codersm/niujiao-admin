package org.niujiao.admin.system.infrastructure.mapper;

import org.niujiao.admin.system.application.dto.UserListDTO;
import org.niujiao.admin.system.application.dto.UserListQuery;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.niujiao.admin.system.domain.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * @author niujiao
 * @date 2024/8/2 21:24
 */
@Mapper
public interface UserMapper extends BaseMapper<User> {

	Page<UserListDTO> list(Page<User> pageRequest, @Param("query") UserListQuery query);
}

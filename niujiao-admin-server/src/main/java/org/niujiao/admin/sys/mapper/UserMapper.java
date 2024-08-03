package org.niujiao.admin.sys.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.niujiao.admin.sys.application.dto.UserListQuery;
import org.niujiao.admin.sys.application.dto.UserListResultDTO;
import org.niujiao.admin.sys.domain.User;

/**
 * @author shuming
 * @date 2024/8/2 21:24
 */
@Mapper
public interface UserMapper extends BaseMapper<User> {

	Page<UserListResultDTO> list(Page<User> pageRequest,@Param("query") UserListQuery query);
}

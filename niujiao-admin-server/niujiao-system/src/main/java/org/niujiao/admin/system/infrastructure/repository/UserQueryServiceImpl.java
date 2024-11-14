package org.niujiao.admin.system.infrastructure.repository;

import lombok.RequiredArgsConstructor;
import org.niujiao.admin.system.application.dto.UserDTO;
import org.niujiao.admin.system.application.dto.UserListDTO;
import org.niujiao.admin.system.application.dto.UserListQuery;
import org.niujiao.admin.system.application.service.UserApplicationQueryService;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.niujiao.admin.system.domain.entity.User;
import org.niujiao.admin.system.infrastructure.mapper.UserMapper;
import org.niujiao.admin.system.infrastructure.utils.PageUtils;
import org.springframework.stereotype.Service;
import org.niujiao.common.bean.PageResult;
import org.niujiao.admin.system.application.convert.UserServiceConvert;

/**
 * @author niujiao
 * @date 2024/8/3 13:26
 */
@Service
@RequiredArgsConstructor
public class UserQueryServiceImpl implements UserApplicationQueryService {

	private final UserMapper userMapper;

	private final UserServiceConvert userServiceConvert;

	@Override
	public PageResult<UserListDTO> list(UserListQuery query) {
		Page<User> pageRequest = PageUtils.convert(query.getPageNo(), query.getPageSize());
		Page<UserListDTO> pageResult = userMapper.list(pageRequest, query);
		return PageUtils.assembly(pageResult);
	}

	@Override
	public UserDTO get(Long userId) {
		User user = userMapper.selectById(userId);
		return userServiceConvert.assembleUserDTO(user);
	}
}

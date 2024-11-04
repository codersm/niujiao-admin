package org.niujiao.admin.system.application.service;

import org.niujiao.admin.system.application.convert.UserServiceConvert;
import org.niujiao.admin.system.application.dto.UserCreateCommand;
import org.niujiao.admin.system.domain.entity.User;
import org.niujiao.admin.system.infrastructure.mapper.UserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * @author niujiao
 * @date 2024/8/3 11:54
 */
@Service
@RequiredArgsConstructor
public class UserApplicationService {

	private final UserMapper userMapper;

	private final UserServiceConvert userServiceConvert;

	public Long create(UserCreateCommand userCreateCommand) {
		User user = userServiceConvert.convert(userCreateCommand);
		// todo 初始化步骤及校验
		userMapper.insert(user);
		return user.getUserId();
	}
}

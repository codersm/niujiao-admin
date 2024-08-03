package org.niujiao.admin.sys.application.service;

import lombok.RequiredArgsConstructor;
import org.niujiao.admin.sys.application.convert.UserServiceConvert;
import org.niujiao.admin.sys.application.dto.UserCreateDTO;
import org.niujiao.admin.sys.domain.User;
import org.niujiao.admin.sys.mapper.UserMapper;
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

	public Long create(UserCreateDTO userCreateDTO) {
		User user = userServiceConvert.convert(userCreateDTO);
		// todo 初始化步骤及校验
		userMapper.insert(user);
		return user.getUserId();
	}
}

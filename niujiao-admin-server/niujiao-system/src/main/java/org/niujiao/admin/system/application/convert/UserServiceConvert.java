package org.niujiao.admin.system.application.convert;

import org.niujiao.admin.system.application.dto.UserCreateCommand;
import org.niujiao.admin.system.application.dto.UserDTO;
import org.niujiao.admin.system.domain.entity.User;
import org.mapstruct.Mapper;

/**
 * @author niujiao
 * @date 2024/8/3 12:04
 */
@Mapper(componentModel = "spring")
public interface UserServiceConvert {

	/**
	 * 转换
	 * @param userCreateCommand
	 * @return
	 */
	User convert(UserCreateCommand userCreateCommand);

	UserDTO assembleUserDTO(User user);
}

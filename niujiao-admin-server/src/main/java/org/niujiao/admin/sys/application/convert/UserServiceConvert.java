package org.niujiao.admin.sys.application.convert;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.niujiao.admin.sys.application.dto.UserCreateDTO;
import org.niujiao.admin.sys.domain.User;

/**
 * @author niujiao
 * @date 2024/8/3 12:04
 */
@Mapper(componentModel = "spring")
public interface UserServiceConvert {

	/**
	 * 转换
	 * @param userCreateDTO
	 * @return
	 */
	User convert(UserCreateDTO userCreateDTO);
}

package org.niujiao.admin.system.application.service;


import org.niujiao.admin.system.application.dto.UserDTO;
import org.niujiao.admin.system.application.dto.UserListQuery;
import org.niujiao.admin.system.application.dto.UserListDTO;
import org.niujiao.common.bean.PageResult;
import org.niujiao.common.bean.Response;

/**
 * @author niujiao
 * @date 2024/8/3 13:26
 */
public interface UserApplicationQueryService {

	PageResult<UserListDTO> list(UserListQuery query);

	UserDTO get(Long userId);
}

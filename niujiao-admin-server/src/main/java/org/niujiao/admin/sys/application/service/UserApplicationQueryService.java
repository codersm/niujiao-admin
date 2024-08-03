package org.niujiao.admin.sys.application.service;

import org.niujiao.admin.common.bean.PageResponse;
import org.niujiao.admin.sys.application.dto.UserListQuery;
import org.niujiao.admin.sys.application.dto.UserListResultDTO;

/**
 * @author shuming
 * @date 2024/8/3 13:26
 */
public interface UserApplicationQueryService {

	PageResponse<UserListResultDTO> list(UserListQuery query);


}

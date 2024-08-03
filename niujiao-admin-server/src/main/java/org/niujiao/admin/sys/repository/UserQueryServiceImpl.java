package org.niujiao.admin.sys.repository;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import org.niujiao.admin.common.bean.PageResponse;
import org.niujiao.admin.sys.application.dto.UserListQuery;
import org.niujiao.admin.sys.application.dto.UserListResultDTO;
import org.niujiao.admin.sys.application.service.UserApplicationQueryService;
import org.niujiao.admin.sys.domain.User;
import org.niujiao.admin.sys.mapper.UserMapper;
import org.springframework.stereotype.Service;

/**
 * @author niujiao
 * @date 2024/8/3 13:26
 */
@Service
@RequiredArgsConstructor
public class UserQueryServiceImpl implements UserApplicationQueryService {

	private final UserMapper userMapper;

	@Override
	public PageResponse<UserListResultDTO> list(UserListQuery query) {
		Page<User> pageRequest = PageUtils.convert(query.getPageNo(), query.getPageSize());
		Page<UserListResultDTO> pageResult = userMapper.list(pageRequest, query);
		return PageUtils.assembly(pageResult);
	}
}

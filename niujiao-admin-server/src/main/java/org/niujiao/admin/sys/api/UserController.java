package org.niujiao.admin.sys.api;

import lombok.RequiredArgsConstructor;
import org.niujiao.admin.common.bean.PageResponse;
import org.niujiao.admin.common.bean.Response;
import org.niujiao.admin.sys.application.dto.UserCreateDTO;
import org.niujiao.admin.sys.application.dto.UserListQuery;
import org.niujiao.admin.sys.application.dto.UserListResultDTO;
import org.niujiao.admin.sys.application.service.UserApplicationQueryService;
import org.niujiao.admin.sys.application.service.UserApplicationService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author shuming
 * @date 2024/8/3 12:27
 */
@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {

	private final UserApplicationService userApplicationService;

	private final UserApplicationQueryService userApplicationQueryService;

	@PostMapping("/create")
	public Response<Long> create(@RequestBody UserCreateDTO dto) {
		return Response.success(userApplicationService.create(dto));
	}

	@PostMapping("/list")
	public Response<PageResponse<UserListResultDTO>> list(@RequestBody UserListQuery query) {
		return Response.success(userApplicationQueryService.list(query));
	}
}

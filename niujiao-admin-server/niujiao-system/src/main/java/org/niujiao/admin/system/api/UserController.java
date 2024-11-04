package org.niujiao.admin.system.api;

import org.niujiao.admin.system.application.dto.UserCreateCommand;
import org.niujiao.admin.system.application.dto.UserListQuery;
import org.niujiao.admin.system.application.dto.UserListDTO;
import org.niujiao.admin.system.application.service.UserApplicationQueryService;
import org.niujiao.admin.system.application.service.UserApplicationService;
import lombok.RequiredArgsConstructor;
import org.niujiao.common.bean.PageResult;
import org.niujiao.common.bean.Response;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author niujiao
 * @date 2024/8/3 12:27
 */
@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {

	private final UserApplicationService userApplicationService;

	private final UserApplicationQueryService userApplicationQueryService;

	@PostMapping("/create")
	public Response<Long> create(@RequestBody UserCreateCommand dto) {
		return Response.success(userApplicationService.create(dto));
	}

	@PostMapping("/list")
	public Response<PageResult<UserListDTO>> list(@RequestBody UserListQuery query) {
		return Response.success(userApplicationQueryService.list(query));
	}
}

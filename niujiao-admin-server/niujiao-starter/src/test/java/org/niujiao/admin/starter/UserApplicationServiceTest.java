package org.niujiao.admin.starter;

import org.niujiao.admin.system.application.dto.UserListDTO;
import org.niujiao.admin.system.application.dto.UserListQuery;
import org.niujiao.admin.system.application.service.UserApplicationQueryService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.niujiao.common.bean.PageResult;
import org.niujiao.common.enums.UserStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * @author niujiao
 * @date 2024/11/4 11:23
 */
@SpringBootTest(classes = StartUpApplication.class)
public class UserApplicationServiceTest {

	@Autowired
	private UserApplicationQueryService userApplicationQueryService;

	@Test
	public void query(){
		UserListQuery query = new UserListQuery();
		PageResult<UserListDTO> list = userApplicationQueryService.list(query);
		Assertions.assertTrue(list.getTotal() > 0);
	}
}

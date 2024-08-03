package org.niujiao.admin.sys.application.dto;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author shuming
 * @date 2024/8/3 13:23
 */
@Data
public class UserListResultDTO {

	private String userName;

	private String nickName;

	private String phone;

	private Boolean isLocked;

	private LocalDateTime createTime;
}

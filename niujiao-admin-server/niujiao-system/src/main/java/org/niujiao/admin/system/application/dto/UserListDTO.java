package org.niujiao.admin.system.application.dto;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author niujiao
 * @date 2024/8/3 13:23
 */
@Data
public class UserListDTO {

	private String userName;

	private String nickName;

	private String phone;

	private Boolean isLocked;

	private LocalDateTime createTime;
}

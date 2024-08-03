package org.niujiao.admin.sys.application.dto;

import lombok.Data;

/**
 * @author shuming
 * @date 2024/8/3 11:59
 */
@Data
public class UserCreateDTO {

	private String userName;

	private String password;

	private String confirmPassword;

	private String nickName;

	private String phone;
}

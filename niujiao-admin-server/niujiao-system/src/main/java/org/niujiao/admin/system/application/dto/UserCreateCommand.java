package org.niujiao.admin.system.application.dto;

import lombok.Data;

import java.io.Serializable;

/**
 * @author niujiao
 * @date 2024/8/3 11:59
 */
@Data
public class UserCreateCommand implements Serializable {

	private String userName;

	private String password;

	private String confirmPassword;

	private String nickName;

	private String phone;
}

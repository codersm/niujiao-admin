package org.niujiao.admin.system.application.dto;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * @author niujiao
 * @date 2024/8/3 13:23
 */
@Data
public class UserListDTO implements Serializable {

	private String userName;

	private String nickName;

	private String phone;

	private Boolean isLocked;

	private LocalDateTime createTime;
}

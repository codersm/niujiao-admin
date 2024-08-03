package org.niujiao.admin.sys.application.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;
import org.niujiao.admin.common.bean.PageRequest;

/**
 * @author niujiao
 * @date 2024/8/3 13:21
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class UserListQuery extends PageRequest {

	private String userName;

	private String phone;
}

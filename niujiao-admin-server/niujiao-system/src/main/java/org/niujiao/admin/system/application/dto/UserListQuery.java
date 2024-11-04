package org.niujiao.admin.system.application.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;
import org.niujiao.common.bean.Page;

/**
 * @author niujiao
 * @date 2024/8/3 13:21
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class UserListQuery extends Page {

	private String userName;

	private String phone;
}

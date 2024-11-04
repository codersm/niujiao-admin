package org.niujiao.admin.system.domain.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * @author niujiao
 * @date 2024/10/25 12:02
 */
@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Permission extends BaseEntity{

	private Long id;

	private Long parentId;

	/**
	 * 权限名称
	 */
	private String name;

	/**
	 * 权限编码
	 */
	private String code;

	/**
	 * 权限类型: 模块、页面、页面模块、按钮
	 */
	private String type;

	/**
	 * 是否展示
	 */
	private Boolean display;

	private String icon;
}

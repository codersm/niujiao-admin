package org.niujiao.admin.system.domain.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * @author niujiao
 * @date 2024/10/25 11:58
 */
@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Role extends BaseEntity{

	private Long id;

	private String name;

	private String description;

	private Boolean builtIn;
}

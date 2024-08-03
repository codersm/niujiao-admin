package org.niujiao.admin.common.bean;

import lombok.Data;

import java.io.Serializable;

/**
 * @author niujiao
 * @date 2024/8/3 13:15
 */
@Data
public class PageRequest implements Serializable {

	private Integer pageNo;

	private Integer pageSize;
}

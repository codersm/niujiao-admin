package org.niujiao.admin.common.bean;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * @author niujiao
 * @date 2024/8/3 13:16
 */
@Data
public class PageResponse<T> implements Serializable {

	private Integer pageNo;

	private Integer pageSize;

	private Long total;

	private List<T> content;
}

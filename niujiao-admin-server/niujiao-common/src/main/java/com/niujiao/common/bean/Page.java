package com.niujiao.common.bean;

import lombok.Data;

import java.io.Serializable;

/**
 * @author niujiao
 * @date 2024/8/3 13:15
 */
@Data
public class Page implements Serializable {

	private Integer pageNo;

	private Integer pageSize;
}

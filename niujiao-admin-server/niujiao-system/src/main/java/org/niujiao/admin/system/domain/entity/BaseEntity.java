package org.niujiao.admin.system.domain.entity;

import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.Version;
import lombok.Data;

import java.util.Date;

/**
 * @author niujiao
 * @date 2024/8/2 20:34
 */
@Data
public class BaseEntity implements java.io.Serializable {

	/**
	 * 创建时间
	 */
	private Date createTime;

	/**
	 * 更新时间
	 */
	private Date updateTime;

	/**
	 * 创建人
	 */
	private Long createUserId;

	/**
	 * 更新人
	 */
	private Long updateUserId;

	/**
	 * 逻辑删除
	 */
	@TableLogic
	private Integer isDeleted;

	/**
	 * 版本
	 */
	@Version
	private Integer version;
}

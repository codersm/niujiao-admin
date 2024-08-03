package org.niujiao.admin.sys.domain;

import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.Version;
import lombok.Data;

import java.util.Date;

/**
 * @author shuming
 * @date 2024/8/2 20:34
 */
@Data
public class BaseEntity implements java.io.Serializable {

	private Date createTime;

	private Date updateTime;

	private Long createUserId;

	private Long updateUserId;

	@TableLogic
	private Integer isDeleted;

	@Version
	private Integer version;
}

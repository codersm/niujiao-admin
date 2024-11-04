package org.niujiao.admin.system.domain.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

/**
 * @author niujiao
 * @date 2024/7/31 17:16
 */
@TableName("ops_user")
@EqualsAndHashCode(callSuper = true)
@Data
public class User extends BaseEntity {

	/**
	 * 用户id
	 */
	@TableId(type = IdType.AUTO)
	private Long userId;

	/**
	 * 用户名
	 */
	private String userName;

	/**
	 * 昵称
	 */
	private String nickName;

	/**
	 * 手机号
	 */
	private String phone;

	/**
	 * 头像
	 */
	private String avatar;

	/**
	 * 密码
	 */
	private String password;

	/**
	 * 密码盐
	 */
	private String salt;

	/**
	 * 是否锁定
	 */
	private Boolean isLocked;

	/**
	 * 锁定原因
	 */
	private String lockReason;

	/**
	 * 锁定过期时间
	 */
	private Date lockExpirationTime;
}

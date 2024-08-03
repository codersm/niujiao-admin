package org.niujiao.admin.common.constant;

import lombok.Getter;

/**
 * @author niujiao
 * @date 2024/8/3 12:22
 */
@Getter
public enum ResponseCode {

	SUCCESS(200, "成功"),

	FAIL(500, "失败"),

	UNAUTHORIZED(401, "未授权"),

	FORBIDDEN(403, "禁止访问"),

	NOT_FOUND(404, "未找到"),

	METHOD_NOT_ALLOWED(405, "方法不允许"),

	REQUEST_TIMEOUT(408, "请求超时"),

	TOO_MANY_REQUESTS(429, "请求过多");

	private final int code;

	private final String msg;

	ResponseCode(int code, String msg) {
		this.code = code;
		this.msg = msg;
	}


}

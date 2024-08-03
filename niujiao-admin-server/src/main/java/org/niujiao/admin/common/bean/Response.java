package org.niujiao.admin.common.bean;

import lombok.Data;
import org.niujiao.admin.common.constant.ResponseCode;

import java.io.Serializable;

/**
 * @author shuming
 * @date 2024/8/3 12:20
 */
@Data
public class Response<T> implements Serializable {

	private int code;

	private String msg;

	private T data;


	/**
	 * 成功
	 * @param data
	 * @return
	 * @param <T>
	 */
	public static <T> Response<T> success(T data) {
		Response<T> response = new Response<>();
		response.setCode(ResponseCode.SUCCESS.getCode());
		response.setMsg(ResponseCode.SUCCESS.getMsg());
		response.setData(data);
		return response;
	}

	/**
	 * 失败
	 * @param data
	 * @return
	 * @param <T>
	 */
	public static <T> Response<T> fail(T data) {
		Response<T> response = new Response<>();
		response.setCode(ResponseCode.FAIL.getCode());
		response.setMsg(ResponseCode.FAIL.getMsg());
		response.setData(data);
		return response;
	}
}

package com.niujiao.common.bean;

import com.niujiao.common.constant.ResponseCode;
import lombok.Data;

import java.io.Serializable;

/**
 * @author niujiao
 * @date 2024/8/3 12:20
 */
@Data
public class Response<T> implements Serializable {

	/**
	 * 请求结果状态
	 */
	private int status;

	/**
	 * 错误状态码
	 */
	private String code;

	/**
	 * 错误简述
	 */
	private String message;

	/**
	 * 错误详情
	 */
    private Object details;

	/**
	 * 数据
	 */
	private T data;


	/**
	 * 成功
	 * @param data
	 * @return
	 * @param <T>
	 */
	public static <T> Response<T> success(T data) {
		Response<T> response = new Response<>();
		response.setStatus(ResponseCode.SUCCESS.getCode());
		response.setMessage(ResponseCode.SUCCESS.getMsg());
		response.setData(data);
		return response;
	}

	/**
	 * 失败
	 * @return
	 * @param <T>
	 */
	public static <T> Response<T> fail(int status,String code,String message,String detail) {
		Response<T> response = new Response<>();
		response.setStatus(status);
		response.setCode(code);
		response.setMessage(message);
		return response;
	}

	/**
	 * 失败
	 * @return
	 * @param <T>
	 */
	public static <T> Response<T> fail(int status,String code,String message) {
		return fail(status,code,message,null);
	}
}

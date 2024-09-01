package org.niujiao.admin.common.bean;

import lombok.Getter;
import org.springframework.context.ApplicationEvent;

import java.util.Date;


/**
 * 通用事件基类
 *
 * @param <T>
 */
@Getter
public class GenericEvent<T> extends ApplicationEvent {

	private final T data;

	private final Date createTime;

	private final String eventType;

	public GenericEvent(T entity) {
		this(entity, "");
	}

	public GenericEvent(T entity, String eventType) {
		super("");
		this.data = entity;
		this.eventType = eventType;
		this.createTime = new Date();
	}
}

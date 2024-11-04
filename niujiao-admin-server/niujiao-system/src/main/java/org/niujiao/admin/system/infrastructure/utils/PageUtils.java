package org.niujiao.admin.system.infrastructure.utils;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.niujiao.common.bean.PageResult;
import org.niujiao.common.constant.NumberPool;

import java.util.Objects;

/**
 * @author niujiao
 * @date 2024/8/3 13:33
 */
public final class PageUtils {
	public static <T> Page<T> convert(Integer pageNo, Integer pageSize) {
		if (Objects.isNull(pageNo) || pageNo < NumberPool.ONE) {
			pageNo = NumberPool.ONE;
		}
		if (Objects.isNull(pageSize) || pageSize < NumberPool.ONE) {
			pageSize = NumberPool.TEN;
		} else if (pageSize > NumberPool.HUNDRED) {
			pageSize = NumberPool.HUNDRED;
		}
		return Page.of(pageNo, pageSize);
	}

	public static <T> PageResult<T> assembly(Page<T> pageResult) {
		PageResult<T> ret = new PageResult<>();
		ret.setPageNo((int) pageResult.getCurrent());
		ret.setPageSize((int) pageResult.getPages());
		ret.setTotal(pageResult.getTotal());
		ret.setContent(pageResult.getRecords());
		return ret;
	}
}

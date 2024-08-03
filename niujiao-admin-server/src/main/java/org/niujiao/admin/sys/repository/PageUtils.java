package org.niujiao.admin.sys.repository;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.niujiao.admin.common.bean.PageResponse;
import org.niujiao.admin.common.constant.NumberPool;
import org.niujiao.admin.sys.application.dto.UserListResultDTO;
import org.niujiao.admin.sys.domain.User;

import java.util.Objects;

/**
 * @author niujiao
 * @date 2024/8/3 13:33
 */
public final class PageUtils {
	public static Page<User> convert(Integer pageNo, Integer pageSize) {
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

	public static <T> PageResponse<T> assembly(Page<T> pageResult) {
		PageResponse<T> ret = new PageResponse<>();
		ret.setPageNo((int) pageResult.getCurrent());
		ret.setPageSize((int) pageResult.getPages());
		ret.setTotal(pageResult.getTotal());
		ret.setContent(pageResult.getRecords());
		return ret;
	}
}

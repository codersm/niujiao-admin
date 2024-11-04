package org.niujiao.admin.system.config;

import com.baomidou.mybatisplus.extension.plugins.handler.DataPermissionHandler;
import com.baomidou.mybatisplus.extension.toolkit.SqlParserUtils;
import lombok.extern.slf4j.Slf4j;
import net.sf.jsqlparser.JSQLParserException;
import net.sf.jsqlparser.expression.Expression;
import net.sf.jsqlparser.expression.operators.conditional.AndExpression;
import net.sf.jsqlparser.parser.CCJSqlParserUtil;

/**
 * @author niujiao
 * @date 2024/11/4 19:15
 */
@Slf4j
public class NiujiaoDataPermissionHandler implements DataPermissionHandler {

	@Override
	public Expression getSqlSegment(Expression where, String mappedStatementId) {
		log.info("where:{},mappedStatementId:{}",where, mappedStatementId);
		try {
			return new AndExpression(where, CCJSqlParserUtil.parseCondExpression(" 2= 2"));
		} catch (JSQLParserException e) {
			throw new RuntimeException(e);
		}
	}
}

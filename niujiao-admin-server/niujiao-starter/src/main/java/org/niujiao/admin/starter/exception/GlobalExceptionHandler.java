package org.niujiao.admin.starter.exception;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import com.niujiao.common.bean.Response;
import org.springframework.http.HttpStatus;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MissingPathVariableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.NoHandlerFoundException;
import org.springframework.web.servlet.resource.NoResourceFoundException;

/**
 * 全局异常处理器
 *
 * @author Lion Li
 */
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * 请求方式不支持
     */
    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public Response<Void> handleHttpRequestMethodNotSupported(HttpRequestMethodNotSupportedException e,
                                                              HttpServletRequest request) {
        String requestUri = request.getRequestURI();
        log.warn("请求地址'{}',不支持'{}'请求", requestUri, e.getMethod());
        return Response.fail(HttpStatus.METHOD_NOT_ALLOWED.value(), HttpStatus.METHOD_NOT_ALLOWED.getReasonPhrase(), e.getMessage());
    }


    @ExceptionHandler(value = {MissingPathVariableException.class, MethodArgumentTypeMismatchException.class})
    public Response<Void> handleMissingPathVariableException(Exception e, HttpServletRequest request) {
        String requestUri = request.getRequestURI();
        return Response.fail(HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.toString(), HttpStatus.BAD_REQUEST.getReasonPhrase());
    }

    /**
     * 找不到路由
     */
    @ExceptionHandler(value = {NoResourceFoundException.class,NoHandlerFoundException.class})
    public Response<Void> handleNoHandlerFoundException(Exception e, HttpServletRequest request) {
        String requestUri = request.getRequestURI();
        log.error("请求地址'{}'不存在.", requestUri);
        return Response.fail(HttpStatus.NOT_FOUND.value(), HttpStatus.NOT_FOUND.toString(), HttpStatus.NOT_FOUND.getReasonPhrase());
    }

    /**
     * 系统异常
     */
    @ExceptionHandler(Exception.class)
    public Response<Void> handleException(Exception e, HttpServletRequest request) {
        String requestUri = request.getRequestURI();
        log.error("请求地址'{}',发生系统异常.", requestUri, e);
        return Response.fail(HttpStatus.INTERNAL_SERVER_ERROR.value(),
                HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase(), e.getMessage());
    }

}

package com.deep.ground.common.exception;



import com.deep.ground.common.vo.ApiResponse;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.validation.BindException;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;

import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;
import java.util.Objects;


@RestControllerAdvice
public class GlobalExceptionHandler {

    private final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    /**
     * 系统异常
     */
    @ExceptionHandler(Exception.class)
    public ApiResponse<?> handleException(Exception e) {
        log.error("System Exception: ", e);
        return ApiResponse.error(SxkfExceptionEnum.SYSTEM_ERROR.getCode(), e.getMessage());
    }

    /**
     * 自定义异常
     */
    @ExceptionHandler(SxkfException.class)
    public ApiResponse<?> handleInsuranceException(SxkfException e) {
        log.error("SxkfException: {}", e.getMsg());
        return ApiResponse.error(e.getCode(), e.getMsg());
    }

    /**
     * MethodArgumentNotValidException 异常捕获
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ApiResponse<?> notValidExceptionHandle(MethodArgumentNotValidException e) {
        BindingResult bindingResult = e.getBindingResult();
        Objects.requireNonNull(bindingResult.getFieldError());
        return ApiResponse.error(SxkfExceptionEnum.PARAM_ERROR.getCode(),
                bindingResult.getFieldError().getField() + " " + bindingResult.getFieldError().getDefaultMessage());
    }

    /**
     * BindException异常捕获
     */
    @ExceptionHandler(BindException.class)
    public ApiResponse<?> bindExceptionHandler(BindException e) {
        List<FieldError> fieldErrors = e.getBindingResult().getFieldErrors();
        String messages = StringUtils.join(fieldErrors.stream()
                .map(DefaultMessageSourceResolvable::getDefaultMessage).toArray(), ";");
        return ApiResponse.error(SxkfExceptionEnum.PARAM_ERROR.getCode(), messages);
    }
//
//    /**
//     * ConstraintViolationException 异常捕获
//     */
//    @ExceptionHandler(ConstraintViolationException.class)
//    public ApiResponse<?> ConstraintViolationException(ConstraintViolationException e) {
//        ConstraintViolation<?> violation = e.getConstraintViolations().iterator().next();
//        String path = ((PathImpl) violation.getPropertyPath()).getLeafNode().getName();
//        String resultMessage = String.format("参数%s%s", path, violation.getMessage());
//        return ApiResponse.error(SxkfExceptionEnum.PARAM_ERROR.getCode(),
//                resultMessage);
//    }

    /**
     * MissingServletRequestParameterException 异常捕获
     */
    @ExceptionHandler(MissingServletRequestParameterException.class)
    public ApiResponse<?> MissingServletRequestParameterException(MissingServletRequestParameterException e) {
        String name = e.getParameterName();
        String type = e.getParameterType();
        String value = e.getMessage();
        log.info(value);
        String message = String.format("参数%s为空,type:%s,value:%s", name, type, value);
        return ApiResponse.error(SxkfExceptionEnum.PARAM_ERROR.getCode(),
                message);
    }






}

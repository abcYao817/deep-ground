package com.deep.ground.common.exception;

import lombok.Getter;

/**
 * @author Eliauk
 */
@Getter
public class ErrorCodeException extends RuntimeException {

    private String code;
    private String msg;

    public ErrorCodeException(String msg) {
        this.msg = msg;
        this.code = "500";
    }

    public ErrorCodeException(String code, String msg) {
        this.msg = msg;
        this.code = code;
    }

    public ErrorCodeException(ErrorCodeExceptionEnum errorCodeExceptionenum) {
        this(errorCodeExceptionenum.getCode(), errorCodeExceptionenum.getMsg());
    }

}

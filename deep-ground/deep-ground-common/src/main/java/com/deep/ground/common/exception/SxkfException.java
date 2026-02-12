package com.deep.ground.common.exception;

import lombok.Getter;

@Getter
public class SxkfException extends RuntimeException {

    private final Integer code;
    private final String msg;

    public SxkfException(String msg) {
        this.msg = msg;
        this.code = 500;
    }

    public SxkfException(Integer code, String msg) {
        this.msg = msg;
        this.code = code;
    }

    public SxkfException(SxkfExceptionEnum sxkfExceptionenum) {
        this(sxkfExceptionenum.getCode(), sxkfExceptionenum.getMsg());
    }

}

package com.crichype.common.exception;

import lombok.Getter;

import java.io.Serial;

/**
 * Should be used for 400 HTTP Error Code
 */
@Getter
public class BaseException extends Exception {

    @Serial
    private static final long serialVersionUID = 1L;
    private Object data;


    public BaseException(String message) {
        super(message);
    }

    public BaseException(String message, Object data) {
        super(message);
        this.data = data;
    }

}
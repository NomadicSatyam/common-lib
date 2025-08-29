package com.crichype.common.exception;

import lombok.Getter;

import java.io.Serial;

/**
 * Should be used for 400 HTTP Error Code
 */
@Getter
public class CustomException extends BaseException {

    @Serial
    private static final long serialVersionUID = 1L;
    private String code;

    public CustomException(String message) {
        super(message);
    }

    public CustomException(String message, Object data) {
        super(message, data);
    }

    public CustomException(String message, Object data, String code) {
        super(message, data);
        this.code = code;
    }


}
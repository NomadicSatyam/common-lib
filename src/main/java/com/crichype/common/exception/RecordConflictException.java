package com.crichype.common.exception;

import lombok.Getter;

import java.io.Serial;

/**
 * Should be used for 409 HTTP Status Code
 */
@Getter
public class RecordConflictException extends BaseException {

    @Serial
    private static final long serialVersionUID = 1L;
    public RecordConflictException(String message) {
        super(message);
    }

    public RecordConflictException(String message, Object data) {
        super(message, data);
    }

}
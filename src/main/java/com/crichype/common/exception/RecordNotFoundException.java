package com.crichype.common.exception;

import java.io.Serial;

/**
 * Should be used for 404 HTTP Error Code
 */
public class RecordNotFoundException extends BaseException {

    @Serial
    private static final long serialVersionUID = 1L;

    public RecordNotFoundException(String message) {
        super(message);
    }

    public RecordNotFoundException(String message, Object data) {
        super(message, data);
    }

}
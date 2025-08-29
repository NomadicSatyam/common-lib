package com.crichype.common.handler;

import com.fasterxml.jackson.databind.ser.impl.SimpleFilterProvider;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.json.MappingJacksonValue;

public interface IResponseHandler {

    <T> ResponseEntity<MappingJacksonValue> createSuccessResponse(HttpStatus httpStatus, T data,
                                                                  SimpleFilterProvider simpleFilterProvider);

    <T> ResponseEntity<MappingJacksonValue> createSuccessResponse(HttpStatus httpStatus, T data);

    <T> ResponseEntity<MappingJacksonValue> createSuccessResponse(HttpStatus httpStatus);

    <T> ResponseEntity<MappingJacksonValue> createErrorResponse(HttpStatus httpStatus, String message, T data, String code,Exception exception);

    <T> ResponseEntity<MappingJacksonValue> createErrorResponse(HttpStatus httpStatus, String message, T data, String code);


}
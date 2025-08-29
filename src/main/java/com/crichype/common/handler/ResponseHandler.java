package com.crichype.common.handler;

import com.crichype.common.dto.CommonResponseDTO;
import com.fasterxml.jackson.databind.ser.impl.SimpleFilterProvider;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.MDC;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.json.MappingJacksonValue;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.Optional;

@Slf4j
@Service
public class ResponseHandler implements IResponseHandler {

    @Override
    public <T> ResponseEntity<MappingJacksonValue> createSuccessResponse(HttpStatus httpStatus, T data, SimpleFilterProvider simpleFilterProvider) {
        MappingJacksonValue filterResponse = Optional.ofNullable(data)
                .map(MappingJacksonValue::new)
                .map(response -> {
                    Optional.ofNullable(simpleFilterProvider)
                            .ifPresent(response::setFilters);
                    return response;
                })
                .orElse(null);

        return new ResponseEntity<>(filterResponse, httpStatus);
    }

    @Override
    public <T> ResponseEntity<MappingJacksonValue> createSuccessResponse(HttpStatus httpStatus, T data) {
        return createSuccessResponse(httpStatus, data, null);
    }

    @Override
    public <T> ResponseEntity<MappingJacksonValue> createSuccessResponse(HttpStatus httpStatus) {
        return createSuccessResponse(httpStatus, null, null);
    }

    @Override
    public <T> ResponseEntity<MappingJacksonValue> createErrorResponse(HttpStatus httpStatus, String message, T data, String code, Exception exception) {
        logOnce(exception);
        CommonResponseDTO<T> response = new CommonResponseDTO<>();
        response.setData(data);
        response.setCode(code);
        response.setMessage(StringUtils.hasLength(message) ? message : exception.getMessage());
        MappingJacksonValue filterResponse = new MappingJacksonValue(response);
        return ResponseEntity.status(httpStatus).contentType(MediaType.APPLICATION_JSON).body(filterResponse);
    }

    @Override
    public <T> ResponseEntity<MappingJacksonValue> createErrorResponse(HttpStatus httpStatus, String message, T data, String code) {
        CommonResponseDTO<T> response = new CommonResponseDTO<>();
        response.setData(data);
        response.setCode(code);
        MappingJacksonValue filterResponse = new MappingJacksonValue(response);
        return ResponseEntity.status(httpStatus).contentType(MediaType.APPLICATION_JSON).body(filterResponse);
    }

    // Utility method to ensure the exception is logged only once
    private void logOnce(Exception exception) {
        final String LOGGED_KEY = Thread.currentThread().getName();
        if (MDC.get(LOGGED_KEY) == null) {
            // Log the exception
            log.error("[Global]Exception Occurred: ", exception);
            // Mark it as logged
            MDC.put(LOGGED_KEY, LOGGED_KEY);
        }
    }
}
package com.crichype.common.handler;

import com.crichype.common.constants.Constants;
import com.crichype.common.exception.CustomException;
import com.crichype.common.exception.RecordConflictException;
import com.crichype.common.exception.RecordNotFoundException;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import cz.jirutka.rsql.parser.RSQLParserException;
import feign.FeignException;
import feign.RetryableException;
import io.jsonwebtoken.ExpiredJwtException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.InvalidDataAccessApiUsageException;
import org.springframework.data.mapping.PropertyReferenceException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageConversionException;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.http.converter.json.MappingJacksonValue;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

import static com.crichype.common.constants.Constants.ERROR;
import static com.crichype.common.constants.Constants.MESSAGE;
import static com.crichype.common.constants.MessageConstants.SERVER_DOWN;


@ControllerAdvice
public class GlobalExceptionHandler {
    @Autowired
    private ResponseHandler responseHandler;

    @ExceptionHandler(RecordNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ResponseEntity<MappingJacksonValue> handelRecordNotFoundException(
            RecordNotFoundException recordNotFoundException) {
        return responseHandler.createErrorResponse(HttpStatus.NOT_FOUND, null,
                null, null, recordNotFoundException);
    }

    @ExceptionHandler(ExpiredJwtException.class)
    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    public ResponseEntity<MappingJacksonValue> handleUnauthorizedException(
            ExpiredJwtException expiredJwtException) {
        return responseHandler.createErrorResponse(HttpStatus.UNAUTHORIZED,
                null, null, null, expiredJwtException);
    }

    @ExceptionHandler(RecordConflictException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ResponseEntity<MappingJacksonValue> handleConflictException(
            RecordConflictException recordConflictException) {
        return responseHandler.createErrorResponse(HttpStatus.CONFLICT, null,
                recordConflictException.getData(), null, recordConflictException);
    }

    @ExceptionHandler(CustomException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseEntity<MappingJacksonValue> handleCustomException(
            CustomException customException) {
        return responseHandler.createErrorResponse(HttpStatus.BAD_REQUEST, null,
                customException.getData(), customException.getCode(), customException);
    }

    @ExceptionHandler({RetryableException.class})
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ResponseEntity<MappingJacksonValue> handleIOException(RetryableException retryableException) {
        return this.responseHandler.createErrorResponse(HttpStatus.INTERNAL_SERVER_ERROR,
                SERVER_DOWN, null, "500", retryableException);
    }

    @ExceptionHandler({FeignException.FeignClientException.class})
    public ResponseEntity<MappingJacksonValue> handleBadRequestFeignException(
            FeignException.FeignClientException feignClientException) throws JsonProcessingException {
        JsonNode jsonNode = new ObjectMapper().readTree(feignClientException.contentUTF8());
        return this.responseHandler.createErrorResponse(
                feignClientException.status() == 400 ? HttpStatus.BAD_REQUEST : HttpStatus.NOT_FOUND,
                feignClientException.status() == 400 ? jsonNode.path(MESSAGE).asText() : jsonNode.path(ERROR).asText(),
                null,
                String.valueOf(feignClientException.status()),
                feignClientException
        );
    }

    @ExceptionHandler({RSQLParserException.class,
            InvalidDataAccessApiUsageException.class,
            PropertyReferenceException.class,
            IllegalArgumentException.class,
            HttpMessageNotReadableException.class,
            HttpMessageConversionException.class})
    public ResponseEntity<MappingJacksonValue> handleCommonExceptions(
            Exception exception) {
        return responseHandler.createErrorResponse(
                HttpStatus.BAD_REQUEST,
                String.format(Constants.RSQL_PARSER_ERROR),
                null,
                null,
                exception
        );
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<MappingJacksonValue> handleMethodArgumentNotValidException(
            MethodArgumentNotValidException exception) {
        return responseHandler.createErrorResponse(HttpStatus.BAD_REQUEST,
                exception.getBindingResult().getAllErrors().get(0).getDefaultMessage(),
                null, null, exception);
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<MappingJacksonValue> handleRuntimeException(
            HttpServletRequest request, RuntimeException exception) {
        return responseHandler.createErrorResponse(
                HttpStatus.INTERNAL_SERVER_ERROR,
                String.format(Constants.DYNAMIC_RUNTIME_ERROR_MESSAGE, getFormatEndpoint(request)),
                null,
                null,
                exception
        );
    }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ResponseEntity<MappingJacksonValue> handleInternalServerErrorException(
            Exception exception) {
        return responseHandler.createErrorResponse(HttpStatus.INTERNAL_SERVER_ERROR, null,
                null, null, exception);
    }


    public String getFormatEndpoint(HttpServletRequest request) {
        String[] segments = request.getRequestURI().substring(1).split("/");
        if (segments.length > 0) {
            segments[0] = segments[0].replaceAll("s$", " ");
        }
        return String.join("", segments[0]).replaceAll("\\d+", "").replaceAll(" {2,}", " ").trim();
    }
}
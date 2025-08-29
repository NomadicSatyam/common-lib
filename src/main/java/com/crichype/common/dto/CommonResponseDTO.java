package com.crichype.common.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@JsonInclude(Include.NON_NULL)
public class CommonResponseDTO<T> {

    private T data;
    private String message;
    private String code;

    public CommonResponseDTO() {

    }

    public CommonResponseDTO(String message, String code, T data) {
        this.data = data;
        this.code = code;
        this.message = message;
    }

    public CommonResponseDTO(String message, T data) {
        this.data = data;
        this.message = message;
    }

    public CommonResponseDTO(String message) {
        this.message = message;
    }

}
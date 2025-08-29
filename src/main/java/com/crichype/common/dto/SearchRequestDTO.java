package com.crichype.common.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@RequiredArgsConstructor
public class SearchRequestDTO implements Serializable {
    private String fieldSelectors;
    private String search;
    private Integer pageNo;
    private Integer pageSize;
    private String[] sortBy;
}
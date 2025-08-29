package com.crichype.common.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@NoArgsConstructor
@Component
@Data
public class PaginatedResponseDTO<T> {

    private int totalPages = 0;
    private long totalItems = 0;
    private int currentPage = 0;
    private List<?> response;

}
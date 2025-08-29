package com.crichype.common.utilities;

import com.crichype.common.dto.PaginatedResponseDTO;
import com.crichype.common.dto.SearchRequestDTO;
import com.crichype.common.exception.CustomException;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.Order;
import jakarta.persistence.criteria.Root;
import org.apache.commons.lang3.StringUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import static com.crichype.common.constants.Constants.AGENT_ADDRESSES;
import static com.crichype.common.constants.Constants.ALLOWED_DIRECTIONS;
import static com.crichype.common.constants.Constants.ALLOWED_FIELDS;
import static com.crichype.common.constants.Constants.CITY_NAME;
import static com.crichype.common.constants.Constants.DESC;
import static com.crichype.common.constants.Constants.INVALID_SORT_CRITERIA;
import static com.crichype.common.constants.Constants.INVALID_SORT_DIRECTION;
import static com.crichype.common.constants.Constants.INVALID_SORT_TYPE;
import static com.crichype.common.constants.Constants.STATE_NAME;

@Component
public class PaginationUtils {

    public PaginationUtils() { }

    private static final String[] defaultSortBy =  new String[]{"id,asc"};

    public static Pageable createPageable(Integer pageNo, Integer pageSize, String[] sortBy) {
        Pageable paging;
        pageNo--;
        if (Objects.nonNull(sortBy)) {
            List<Sort.Order> orders = buildSortOrders(sortBy);
            Sort sort = Sort.by(orders);
            paging = PageRequest.of(pageNo, pageSize, sort);
        } else {
            paging = PageRequest.of(pageNo, pageSize);
        }
        return paging;
    }

    public static List<Sort.Order> buildSortOrders(String[] sortBy) {
        List<Sort.Order> orders = new ArrayList<>();
        if (Objects.nonNull(sortBy)) {
            if (sortBy[0].contains(",")) {
                for (String sortOrder : sortBy) {
                    String[] params = sortOrder.split(",");
                    orders.add(new Sort.Order(Sort.Direction.fromString(params[1]), params[0]));
                }
            } else {
                orders.add(new Sort.Order(Sort.Direction.fromString(sortBy[1]), sortBy[0]));
            }
        }
        return orders;
    }

    public static <T> PaginatedResponseDTO<T> buildResponseByPaginationDTO(Page<T> pagedResult) {
        PaginatedResponseDTO<T> paginatedResponseDTO = new PaginatedResponseDTO<>();
        paginatedResponseDTO.setTotalPages(pagedResult.getTotalPages());
        paginatedResponseDTO.setCurrentPage(pagedResult.getPageable().getPageNumber() + 1);
        paginatedResponseDTO.setTotalItems(pagedResult.getTotalElements());
        paginatedResponseDTO.setResponse(pagedResult.getContent());
        return paginatedResponseDTO;
    }

    public static <T> PaginatedResponseDTO<T> buildPaginatedResponse(Page<?> pagedResult, List<T> content) {
        PaginatedResponseDTO<T> paginationResponseDTO = new PaginatedResponseDTO<>();
        paginationResponseDTO.setTotalPages(pagedResult.getTotalPages());
        if (pagedResult.getPageable().isPaged()) {
            paginationResponseDTO.setCurrentPage(pagedResult.getPageable().getPageNumber() + 1);
        }
        paginationResponseDTO.setTotalItems(pagedResult.getTotalElements());
        paginationResponseDTO.setResponse(content);
        return paginationResponseDTO;
    }

    public static Pageable buildPageable(SearchRequestDTO searchRequestDTO) {
        String[] sortBy = Objects.nonNull(searchRequestDTO.getSortBy())
                && searchRequestDTO.getSortBy().length > 0 && StringUtils.isNotBlank(searchRequestDTO.getSortBy()[0])
                ? searchRequestDTO.getSortBy() : defaultSortBy;
        searchRequestDTO.setSortBy(sortBy);
        if (Objects.nonNull(searchRequestDTO.getPageNo()) && Objects.nonNull(searchRequestDTO.getPageSize())) {
            return PaginationUtils.createPageable(searchRequestDTO.getPageNo(),
                    searchRequestDTO.getPageSize(), searchRequestDTO.getSortBy());
        }
        return PaginationUtils.createPageable(1, Integer.MAX_VALUE, searchRequestDTO.getSortBy());
    }

    public <T, J> Order setSortOrders(CriteriaBuilder criteriaBuilder, Root<T> root, String[] sortBy, Class<J> joinClass, Class<T> parentClass) throws CustomException {
        validateSortBy(sortBy);
        String field = sortBy[0];
        String direction = sortBy[1];

        if (field.equalsIgnoreCase(CITY_NAME) || field.equalsIgnoreCase(STATE_NAME)) {
            Join<T, J> join = root.join(AGENT_ADDRESSES);
            return direction.equalsIgnoreCase(DESC)
                    ? criteriaBuilder.desc(join.get(field))
                    : criteriaBuilder.asc(join.get(field));
        } else {
            return direction.equalsIgnoreCase(DESC)
                    ? criteriaBuilder.desc(root.get(field))
                    : criteriaBuilder.asc(root.get(field));
        }
    }

    private static void validateSortBy(String[] sortBy) throws CustomException {
        if (sortBy == null || sortBy.length != 2) {
            throw new CustomException(INVALID_SORT_CRITERIA);
        }
        String field = sortBy[0];
        String direction = sortBy[1];
        if (!ALLOWED_FIELDS.contains(field)) {
            throw new CustomException(INVALID_SORT_TYPE);
        }
        if (!ALLOWED_DIRECTIONS.contains(direction)) {
            throw new CustomException(INVALID_SORT_DIRECTION);
        }
    }

}
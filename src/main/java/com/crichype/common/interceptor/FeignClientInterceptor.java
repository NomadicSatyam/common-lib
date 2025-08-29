package com.crichype.common.interceptor;

import com.crichype.common.constants.Constants;
import feign.RequestInterceptor;
import feign.RequestTemplate;
import jakarta.servlet.http.HttpServletRequest;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.MDC;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Objects;
import java.util.UUID;

import static com.crichype.common.constants.Constants.BEARER;
import static com.crichype.common.constants.Constants.X_CRST_ACCESS_TOKEN;

@Component
public class FeignClientInterceptor implements RequestInterceptor {

    @Autowired
    private HttpServletRequest httpServletRequest;

    @Override
    public void apply(RequestTemplate requestTemplate) {
        //Add request Id logic
        String requestId = MDC.get(Constants.REQUEST_ID);
        if (StringUtils.isBlank(requestId)) {
            requestId = UUID.randomUUID().toString();
        }
        requestTemplate.header(Constants.KONG_REQUEST_ID, requestId);
        try {
            //Add authorization web token logic
            String authHeader = httpServletRequest.getHeader(X_CRST_ACCESS_TOKEN);
            if (Objects.nonNull(authHeader) && authHeader.startsWith(BEARER)) {
                requestTemplate.header(X_CRST_ACCESS_TOKEN, authHeader);
            }
        } catch (Exception exception) {
            // Suppressing exception
        }
    }

}
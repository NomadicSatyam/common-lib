package com.crichype.common.filter;

import com.crichype.common.constants.Constants;
import com.crichype.common.utilities.CommonUtils;
import com.crichype.logging.component.logging.Logger;
import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.MDC;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.UUID;


import static com.crichype.common.constants.Constants.X_CRST_ACCESS_TOKEN;

@Component
public class RequestIdFilter implements Filter {

    @Autowired
    Logger log;
    @Autowired
    private CommonUtils commonUtils;
    @Value("${spring.application.name}")
    private String applicationName;
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
    }

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        HttpServletRequest httpRequest = (HttpServletRequest) servletRequest;
        String requestId = httpRequest.getHeader(Constants.KONG_REQUEST_ID);
        commonUtils.setLoginContextFromAuthToken();
        if (StringUtils.isBlank(requestId)) {
            requestId = UUID.randomUUID().toString();
        }
        MDC.put(Constants.REQUEST_ID, requestId);
        MDC.put(Constants.APP_NAME, applicationName);
        MDC.put(Constants.THREAD_ID, String.valueOf(Thread.currentThread().getId()));
        try {
            filterChain.doFilter(servletRequest, servletResponse);
        } finally {
            MDC.clear();
        }
    }

    @Override
    public void destroy() {
    }
}
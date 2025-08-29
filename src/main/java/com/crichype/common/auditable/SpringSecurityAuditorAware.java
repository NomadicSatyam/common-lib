package com.crichype.common.auditable;


import com.crichype.common.utilities.CommonUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.AuditorAware;
import org.springframework.stereotype.Component;
import java.util.Optional;
@Component
public class SpringSecurityAuditorAware implements AuditorAware<String> {

    @Autowired
    private CommonUtils commonUtils;

    public Optional<String> getCurrentAuditor() {
        commonUtils.setLoginContextFromAuthToken();
        return Optional.ofNullable(commonUtils.getLoginId());
    }
}
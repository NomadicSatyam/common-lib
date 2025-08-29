package com.crichype.common.auditable;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.AuditorAware;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@Configuration
@EnableJpaAuditing(auditorAwareRef = "auditorAwareCustom")
public class AuditingConfig {
    @Bean("auditorAwareCustom")
    public AuditorAware<String> auditorAware() {
        return new SpringSecurityAuditorAware();
    }
}
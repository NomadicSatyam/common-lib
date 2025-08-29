package com.crichype.common.utilities;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Component;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Component
public class MessageUtils {
    private final MessageSource messageSource;

    public MessageUtils(@Qualifier("messageSource") MessageSource messageSource){
        this.messageSource=messageSource;
    }

    public String successResponse(String serviceName){
        List<Object> messageParams = new ArrayList<>();
        messageParams.add(Objects.requireNonNullElse(serviceName, " "));
        return messageSource.getMessage("success.response", messageParams.toArray(), null);
    }
}
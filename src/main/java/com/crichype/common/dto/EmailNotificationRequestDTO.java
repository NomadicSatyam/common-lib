package com.crichype.common.dto;

import lombok.Data;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Data
public class EmailNotificationRequestDTO {

    private Map<String, String> dynamicTemplateInputs = new HashMap<>();

    private List<FileDetailsDTO> fileDetails;

    private String notificationTriggerCode;

    private Map<String, String> recipients = new HashMap<>();
}
package com.crichype.common.config;

import com.crichype.common.constants.Constants;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.web.client.RestTemplate;
import java.util.HashMap;
import java.util.Map;

@Configuration
public class VaultConfig implements InitializingBean {

    @Value(Constants.VAULT_SERVICE_URL)
    private String vaultServiceURL;

    @Value(Constants.APPLICATION_NAME)
    private String springApplicationName;

    @Value(Constants.VAULT_KEYS)
    private String[] vaultKeys;


    private Map<String, String> response;

    @Override
    public void afterPropertiesSet() throws JsonProcessingException {
        response = getAllVaultProperties(vaultKeys);
    }

    private Map<String, String> getAllVaultProperties(String[] vaultKey) throws JsonProcessingException {
        RestTemplate restTemplate = new RestTemplate();
        String url = vaultServiceURL + Constants.VAULT_EXPRESSION;
        Map<String, Object> uriParams = new HashMap<>();
        uriParams.put(Constants.VAULT_PROPERTY_KEY, vaultKey);
        uriParams.put(Constants.SERVICE_NAME, springApplicationName);
        String resultStr = restTemplate.getForObject(url, String.class, uriParams);
        ObjectMapper mapper = new ObjectMapper();
        return mapper.readValue(resultStr, Map.class);
    }

    public String getVaultProperty(String key) {
        return response.get(key);
    }
}
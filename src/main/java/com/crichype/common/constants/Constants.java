package com.crichype.common.constants;

import java.util.Arrays;
import java.util.List;

public class Constants {
    public static final String DATASOURCE_URL = "${spring.datasource.url}";
    public static final String DATASOURCE_USERNAME = "${spring.datasource.username}";
    public static final String DATASOURCE_PASSWORD = "${spring.datasource.password}";
    public static final String DATASOURCE_DRIVER_CLASS_NAME = "${spring.datasource.driverClassName}";
    public static final String APPLICATION_NAME = "${spring.application.name}";
    public static final String SWAGGER_VERSION = "3.0.1";
    public static final String VAULT_SERVICE_URL = "${vault.service-url}";
    public static final String VAULT_KEYS = "#{'${vault.keys}'.split(' ')}";
    public static final String VAULT_EXPRESSION = "?propertyKey={propertyKey}&serviceName={serviceName}";
    public static final String VAULT_PROPERTY_KEY = "propertyKey";
    public static final String SERVICE_NAME = "serviceName";
    public static final String STAR = "*";
    public static final Character CHAR_STAR = '*';
    public static final Character CHAR_PERCENTAGE = '%';
    public static final String LIKE = "=like=";
    public static final String IN = "=in=";
    public static final String GREATER_THAN = "=gt=";
    public static final String GREATER_THAN_OR_EQUAL_TO = "=ge=";
    public static final String LESS_THAN = "=lt=";
    public static final String LESS_THAN_OR_EQUAL_TO = "=le=";
    public static final String BASE_NAME = "classpath:message/messages";
    public static final String ENCODE = "UTF-8";
    public static final String PARAM_NAME = "validation";
    public static final String DOT = ".";
    public static final String SLASH_DOT = "\\.";
    public static final String COLON = ":";


    public static final String COMMA = ",";
    public static final String DATETIMEPATTERN = "yyyy-MM-dd HH:mm:ss";
    public static final String EXTENSION_JRXML = ".jrxml";
    public static final String DYNAMIC_TEMPLATE_REPORT_FOLDER_PATH = "/jrxml/";
    public static final String ATTACHMENT_FILENAME = "attachment;filename=";
    public static final int TOTAL_PAGE_WIDTH = 814;
    public static final int SPACE_BETWEEN_COLS = 0;
    public static final int COLUMN_HEIGHT = 45;
    public static final int BAND_HEIGHT = 45;
    public static final int MARGIN = -4;
    public static final String INTERNAL_SERVER_ERROR = "Something went wrong";
    public static final String EXCEPTION_OCCURRED = "Exception occurred: {}";
    public static final String AES_GCM_NOPADDING = "AES/GCM/NoPadding";
    public static final String AES_METHOD = "AES";
    public static final String ENC = "ENC";
    public static final String CLOSE_BRACKET = ")";
    public static final String TARIFF = "TARIFF";
    public static final String CUSTOMER = "CUSTOMER";
    public static final String AGENT = "AGENT";
    public static final String EQUAL = "==";
    public static final String NOT_EQUAL = "!=";
    public static final String SIMPLE_DATE_FORMAT = "yyyy-MM-dd HH:mm:ss.SSS";
    public static final String DYNAMIC_RUNTIME_ERROR_MESSAGE = "Error while processing the request.";
    public static final String TOKEN_EXPIRED_ERROR_MESSAGE = "Token Expired";
    public static final String RSQL_PARSER_ERROR = "Invalid input. Please check the data and try again.";
    public static final String INVALID_SORT_DIRECTION = "Invalid Sort Direction";
    public static final String INVALID_SORT_CRITERIA = "Sort criteria must contain exactly 2 elements.";
    public static final List<String> ALLOWED_FIELDS = Arrays.asList("code", "name", "email", "phoneNumber", "cityName", "stateName", "terminationDate");
    public static final List<String> ALLOWED_DIRECTIONS = Arrays.asList("ASC", "DESC", "asc", "DESC");
    public static final String INVALID_SORT_TYPE = "Sorting can be done only on Fields CODE,NAME,PHONE,CITY,STATE and EMAIL";
    public static final String CITY_NAME = "cityName";
    public static final String STATE_NAME = "stateName";
    public static final String AGENT_ADDRESSES = "agentAddresses";
    public static final String DESC = "desc";
    public static final String X_CRST_ACCESS_TOKEN = "X-Crst-Access-Token";
    public static final String  LOGIN_ID= "loginId";
    public static final String  BEARER = "Bearer ";
    public static final String MESSAGE = "message";
    public static final String ERROR = "error";
    public static final String DATE_FORMAT_FOR_SEARCH = "yyyy-MM-dd HH:mm:ss.SSS";
    public static final String WILDCARD_ASTERISK = "*";
    public static final String WILDCARD_PERCENT = "%";
    public static final String WILDCARD_FORMAT = "FORMAT";
    public static final String FIRST_NAME = "firstName";
    public static final String LAST_NAME = "lastName";

    public static final String APPLICATION_DEFAULT_TIMEZONE = "America/New_York";
    public static final String REQUEST_ID  = "requestId";
    public static final String THREAD_ID = "threadId";
    public static final String APP_NAME = "applicationName";
    public static final String KONG_REQUEST_ID  = "X-Kong-Request-Id";
    public static final String CACHE_SERVICE_URL = "cache-service.base-url";
    public static final String CACHE_SERVICE_NAME = "cache-service.name";
    public static final String TRIGGER_CODE_REQUIRED = "TriggerCode is required";
    public static final String FILE_NAME_REQUIRED = "FileName is required";
    public static final String FILE_PATH_REQUIRED = "FilePath is required";
    public static final String ATTACHMENT_NAME_LENGTH_INVALID = "File name must be at most 500 characters";
    public static final String ATTACHMENT_PATH_LENGTH_INVALID = "Attachment path must be at most 1000 characters";
    public static final String EMAIL_REGEX = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9]+\\.[a-zA-Z]{2,}$";
    public static final String INVALID_RECIPIENT_EMAIL_ID = "Invalid EmailId format";
    public static final String RECIPIENTS_NOT_MATCHING = "Requested Recipients not matched with Mapped Recipients";
    public static final String NOTIFICATION_TRIGGER_NOT_FOUND = "Notification Trigger code not found";
    public static final String TRIGGER_CODE_CACHE_KEY = "EmailNotificationTriggerCode";
    public static final Integer LENGTH_1000 = 1000;
    public static final Integer LENGTH_500 = 500;


    public static final String DATE_RANGE_PATTERN ="^\\d{4}-\\d{2}-\\d{2}$";
    private Constants() {
    }
}

package com.crichype.common.utilities;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import jakarta.servlet.http.HttpServletRequest;
import org.modelmapper.ModelMapper;
import org.modelmapper.internal.util.Assert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import static com.crichype.common.constants.Constants.BEARER;
import static com.crichype.common.constants.Constants.FIRST_NAME;
import static com.crichype.common.constants.Constants.LAST_NAME;
import static com.crichype.common.constants.Constants.LOGIN_ID;
import static com.crichype.common.constants.Constants.X_CRST_ACCESS_TOKEN;


@Component
public class CommonUtils {

    @Value("${jwt.secret}")
    private String secretKey;
    @Value("${user.default-login-id}")
    private String defaultLoginId;

    public CommonUtils() {
    }

    private static ModelMapper modelMapper;
    @Autowired
    HttpServletRequest httpServletRequest;

    private String userName;
    private String loginId;
    @Autowired
    public void setModelMapperCommon(@Qualifier("defaultModelMapper")ModelMapper modelMapper) {
        CommonUtils.modelMapper = modelMapper;
    }
    public static <T, D> D modelMapper(T sourceClazz, Class<D> destinationClazz) {
        Assert.notNull(sourceClazz, "sourceClazz");
        return modelMapper.map(sourceClazz, destinationClazz);
    }
    public static <T, D> D modelMapper(T source, D destination) {
        Assert.notNull(source, "source");
        modelMapper.map(source, destination);
        return destination;
    }
    public String getLoginId() {
        return loginId;
    }
    public String getUserName() {
        return userName;
    }

    public void setLoginContextFromAuthToken() {
        String authHeader = null;
        try {
            authHeader = httpServletRequest.getHeader(X_CRST_ACCESS_TOKEN);
        } catch (Exception ignored) {
            // Suppress header access issues
        }
        if (authHeader != null && authHeader.startsWith(BEARER)) {
            String token = authHeader.substring(BEARER.length());
            String extractedLoginId = extractLoginIdFromToken(token);
            setLoginId(extractedLoginId);
        } else {
            setLoginId(defaultLoginId);
            setUserName(defaultLoginId);
        }
    }
    private String extractLoginIdFromToken(String token) {
        Claims claims = getAllClaimsFromToken(token);
        if (claims == null) {
            setUserName(defaultLoginId);
            return defaultLoginId;
        }
        String extractedLoginId = claims.get(LOGIN_ID, String.class);
        setUserName(claims);
        return extractedLoginId != null ? extractedLoginId : defaultLoginId;
    }
    private void setUserName(Claims claims) {
        String fullName = buildFullName(
                claims.get(FIRST_NAME, String.class),
                claims.get(LAST_NAME, String.class)
        );
        setUserName((fullName == null || fullName.isBlank()) ? defaultLoginId : fullName);
    }
    private String buildFullName(String firstName, String lastName) {
        return firstName == null ? lastName : lastName == null ? firstName : firstName + " " + lastName;
    }

    private Claims getAllClaimsFromToken(String token) {
        try {
            return Jwts.parser()
                    .setSigningKey(secretKey)
                    .parseClaimsJws(token)
                    .getBody();
        } catch (Exception e) {
            return null;
        }
    }
    private void setLoginId(String loginId) {
        this.loginId = loginId;
    }
    private void setUserName(String userName) {
        this.userName = userName;
    }
}
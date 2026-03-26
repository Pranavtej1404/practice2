// OWNED BY TEAM MEMBER A – DO NOT MODIFY
package com.devresourcehub.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "devresourcehub.jwt")
@Getter
@Setter
public class JwtConfig {
    private String secret;
    private long expiration;
}

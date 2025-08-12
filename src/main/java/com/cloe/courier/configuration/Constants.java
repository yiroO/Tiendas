package com.cloe.courier.configuration;

import com.fasterxml.jackson.annotation.JsonIgnore;
import io.jsonwebtoken.security.Keys;
import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;

@Getter
@Setter
@Configuration
@ConfigurationProperties(prefix = "constant.courier")
public class Constants {
    private String secretKey;
    private Integer expiration;

    @JsonIgnore
    public SecretKey getKey() {
        return (SecretKey) Keys.hmacShaKeyFor(this.secretKey.getBytes(StandardCharsets.UTF_8));
    }
}

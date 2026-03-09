package com.nacostest.app.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Data
@Configuration
@ConfigurationProperties(prefix = "load")
public class LoadProperties {
    private String aaa;
    private String bbb;
    private String ccc;
    private String ddd;
}

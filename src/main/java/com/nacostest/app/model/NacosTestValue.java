package com.nacostest.app.model;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.stereotype.Component;

@Getter
@Setter
@Component
@ConfigurationProperties(prefix = "nacos.test")
public class NacosTestValue {
    private String aaa = "default";
    private String bbb = "default";
    private String ccc = "default";
}
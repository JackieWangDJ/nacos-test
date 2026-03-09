package com.nacostest.app.controller;

import com.nacostest.app.config.LoadProperties;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/test")
public class TestController {
    @Autowired
    private LoadProperties loadProperties;
    @GetMapping("/hello")
    public String hello() {
        String aaa = loadProperties.getAaa();
        String bbb = loadProperties.getBbb();
        String ccc = loadProperties.getCcc();
        String ddd = loadProperties.getDdd();
        log.info("loadProperties: aaa: {}, bbb: {}, ccc: {}, ddd: {}", aaa, bbb, ccc, ddd);
        return "hello world";
    }

    @GetMapping("/getNacosTestValue")
    public Map<String, String> getNacosTestValue() {
        Map<String, String> result = new HashMap<>();
        result.put("aaa", loadProperties.getAaa());
        result.put("bbb", loadProperties.getBbb());
        result.put("ccc", loadProperties.getCcc());
        return result;
    }
}

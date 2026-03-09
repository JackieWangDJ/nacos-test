// package com.nacostest.app.aware;
//
// import com.nacostest.app.config.LoadProperties;
// import lombok.extern.slf4j.Slf4j;
// import org.springframework.beans.BeansException;
// import org.springframework.context.ApplicationContext;
// import org.springframework.context.ApplicationContextAware;
// import org.springframework.stereotype.Component;
//
// @Slf4j
// @Component
// public class TestApplicationAware implements ApplicationContextAware {
//     @Override
//     public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
//         LoadProperties bean = applicationContext.getBean(LoadProperties.class);
//         log.info("bean: {}", bean);
//     }
// }

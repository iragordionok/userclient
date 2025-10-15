package com.example.userclient.config;

import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConditionalOnClass(name = "com.example.userclient.UserClient")
@EnableFeignClients(basePackages = "com.example.userclient.controller")
@EnableConfigurationProperties(UserClientProperties.class)
public class UserClientAutoConfig {
}

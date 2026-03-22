package com.app.web_server.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class ConfigLoader {

    @Value("${spring.application.port}")
    private int port;

    public Config load() {
        return new Config(port);
    }
}
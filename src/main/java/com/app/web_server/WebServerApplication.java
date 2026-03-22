package com.app.web_server;

import com.app.web_server.config.Config;
import com.app.web_server.config.ConfigLoader;
import com.app.web_server.server.ServerListenerThread;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;


@SpringBootApplication
public class WebServerApplication {

	public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(WebServerApplication.class, args);
        ConfigLoader configLoader = context.getBean(ConfigLoader.class);
        Config config = configLoader.load();

        System.out.println(String.format("Server is running and listening on port: %d", config.getPort()));

        try{
            ServerListenerThread serverListenerThread = new ServerListenerThread(config);
            serverListenerThread.start();
        }catch(Exception e){
            throw new RuntimeException("Failed to create listener", e);
        }
    }

}

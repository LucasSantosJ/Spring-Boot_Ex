package com.farmacia.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;

@Configuration
public class ConnectionConfiguration {
    @Value("${database.url}")
    private String url;
    @Value("${database.username}")
    private String username;
    @Value("${database.password}")
    private String password;


    @Bean
    @Profile("mysql")
    //@Primary caso os testes falhem na hora da execuçao
    public Connection connectionMySql() {
        return new Connection(url, username, password);
    }
    @Profile("mongo")
    @Bean(name = "connectionMongoDB")
    public Connection connectionMongo() {
        return new Connection(url, username, password);
    }
}
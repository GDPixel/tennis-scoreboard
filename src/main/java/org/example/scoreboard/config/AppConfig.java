package org.example.scoreboard.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.context.annotation.PropertySource;

@Configuration
@PropertySource("classpath:application.properties")
@ComponentScan({
        "org.example.scoreboard.repository",
        "org.example.scoreboard.service",
        "org.example.scoreboard.mapper"}
)

@Import(HibernateConfig.class)
public class AppConfig {
}

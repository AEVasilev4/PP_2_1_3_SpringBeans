package app.config;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import javax.management.timer.Timer;

@Configuration
@ComponentScan(basePackages = "app")
public class AppConfig {
    @Bean

    public Timer getTimer(){
        return new Timer();
    }
}

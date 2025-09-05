package com.github.com.italokelmyy.gerenciadorDeTarefas.Configuration;

import javax.sql.DataSource;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
@Profile("dev")
public class DataSourcerConfig {

    @Bean
    public DataSource dataSource() {
        return DataSourceBuilder.create()
                .url("jdbc:mysql://localhost:3306/gerenciadorDeTarefas?useSSL=false&serverTimezone=UTC")
                .username("italo")
                .password(System.getenv("DB_PASSWORD"))
                .build();
    }

}

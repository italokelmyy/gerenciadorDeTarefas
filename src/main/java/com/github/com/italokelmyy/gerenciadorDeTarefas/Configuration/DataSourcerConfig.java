package com.github.com.italokelmyy.gerenciadorDeTarefas.Configuration;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
@Profile("dev")
public class DataSourcerConfig {


    @Value("${SPRING_DATASOURCE_USERNAME}")
    private String datasourceUsername;
    @Value("${SPRING_DATASOURCE_PASSWORD}")
    private String senha;

    @Bean
    public DataSource dataSource() {
        return DataSourceBuilder.create()
                .url("jdbc:mysql://localhost:3306/nome_do_banco?useSSL=false&serverTimezone=UTC")
                .username(datasourceUsername)
                .password(senha)
                .build();
    }

}

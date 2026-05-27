package com.zubair.hotelhunt.configs;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
   public ModelMapper mapper(){
        return new ModelMapper();
    }

}

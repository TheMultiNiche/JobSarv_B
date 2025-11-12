package com.jobsarv.config;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ModelMapperConfig {
    
    @Bean
    public ModelMapper modelMapper() {
        ModelMapper modelMapper = new ModelMapper();
        
        // Add any custom mappings or configurations here if needed
        // For example:
        // modelMapper.getConfiguration()
        //     .setMatchingStrategy(MatchingStrategies.STRICT);
        
        return modelMapper;
    }
}

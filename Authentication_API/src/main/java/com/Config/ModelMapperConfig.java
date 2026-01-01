package com.Config;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ModelMapperConfig {
	
	 @Bean
	    public ModelMapper modelMapper() {
	        ModelMapper mapper = new ModelMapper();
	        mapper.getConfiguration().setSkipNullEnabled(false); // Ensure all fields map
	        return mapper;
	    }

}

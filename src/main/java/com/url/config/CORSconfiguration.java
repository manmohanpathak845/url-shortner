package com.url.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CORSconfiguration {
	
	@Bean
	public WebMvcConfigurer cordConfigurer() {
		
		return new WebMvcConfigurer() {
			
			public void addCorsMappings(CorsRegistry corsRegistry) {
				
				corsRegistry.addMapping("/**")
							.allowedOriginPatterns("*")
							.allowedMethods("GET","POST","PUT","DELETE")
							.allowedHeaders("*")
							.allowCredentials(true);
				
			}
			
		};
		
	}
//done
}

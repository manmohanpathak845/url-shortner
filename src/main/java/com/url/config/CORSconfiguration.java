package com.url.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CORSconfiguration {
	
	public WebMvcConfigurer cordConfigurer() {
		
		return new WebMvcConfigurer() {
			
			public void addCorsMappings(CorsRegistry corsRegistry) {
				
				corsRegistry.addMapping("/**")
							.allowedOrigins("http://127.0.0.1:3000")
							.allowedMethods("GET","POST","PUT","DELETE")
							.allowedHeaders("*")
							.allowCredentials(true);
				
			}
			
		};
		
	}

}

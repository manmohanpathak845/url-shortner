package com.url.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UrlRequest {
	
	@NotBlank(message = "URL cannot Be Empty")
	private String OriginalUrl;

}

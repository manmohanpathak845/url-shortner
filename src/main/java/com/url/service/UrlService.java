package com.url.service;

import com.url.dto.urlResponse;
import com.url.entity.UrlMapping;

public interface UrlService {
	
	urlResponse createShortUrl(String originalUrl);

	UrlMapping saveUrl(UrlMapping url);
	
	String getOriginalUrl(String shortCode);
}

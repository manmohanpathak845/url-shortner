package com.url.controller;

import java.net.URI;

import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.url.dto.UrlRequest;
import com.url.dto.urlResponse;
import com.url.service.UrlService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/url")
@Validated
public class UrlController {
	
	private UrlService urlService;
	
	

	public UrlController(UrlService urlService) {
		
		this.urlService = urlService;
	}

	@PostMapping("/shorten")
	public urlResponse shortnerUrl(@Valid @RequestBody UrlRequest urlRequest) {
		
		return urlService.createShortUrl(urlRequest.getOriginalUrl());	
	}
	
	@GetMapping("/{shortCode}")
	public ResponseEntity<Void> redirectToOriginalUrl(@PathVariable String shortCode){
		
		String originalUrl = urlService.getOriginalUrl(shortCode);
		
		HttpHeaders headers = new HttpHeaders();
		
		headers.setLocation(URI.create(originalUrl));
		
		return ResponseEntity
				.status(302)
				.headers(headers)
				.build();
		
	}
	
	
	
	

}

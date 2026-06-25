package com.url.service.imple;

import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.url.dto.urlResponse;
import com.url.entity.UrlMapping;
import com.url.repository.UrlRepository;
import com.url.service.UrlService;

@Service
public class UrlServiceImple implements UrlService{

	
	private  UrlRepository urlRepository;
	
	
	
	public UrlServiceImple(UrlRepository urlRepository) {
		this.urlRepository = urlRepository;
	}

	
	@Override
	public UrlMapping saveUrl(UrlMapping url) {
		
		return urlRepository.save(url);
	}


	@Override
	public urlResponse createShortUrl(String originalUrl) {
		// TODO Auto-generated method stub
		if(originalUrl == null || originalUrl.isBlank()) {
			throw new IllegalArgumentException("URL must not be null or blank");
		}
		
		if(!originalUrl.startsWith("http://") && !originalUrl.startsWith("https://")) {
			originalUrl = "https://" + originalUrl;
		}
		
		
		 String shortCode = generateShortCode();
		
		UrlMapping url = UrlMapping.builder()
				.originalUrl(originalUrl)
				.shortCode(shortCode)
				.createdAt(LocalDateTime.now())
				.clickCount(0L)
				.build();
		
		saveUrl(url);
		
		shortCode = "http://localhost:8080/api/url/"+shortCode;
				
		
		return new urlResponse(originalUrl, shortCode);
		
	}
	
	

	private String generateShortCode() {
		String code ;
		do {
			code = UUID.randomUUID()
					.toString()
					.replace("-", "")
					.substring(0,6);
		}while(urlRepository.existsByShortCode(code));
		
		return code;
		
	}


	@Override
	@Transactional
	public String getOriginalUrl(String shortCode) {
		// TODO Auto-generated method stub
		UrlMapping url = urlRepository
				.findByShortCode(shortCode)
				.orElseThrow(()-> new RuntimeException("Short URL not Found"));
		
		url.setClickCount(url.getClickCount()+1);
		
		urlRepository.save(url);
		
		return url.getOriginalUrl();
	}
}

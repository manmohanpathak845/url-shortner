package com.url.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UrlMapping {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name = "original_url" , nullable = false, length = 	2045)
	private String originalUrl;
	
	@Column(name = "short_code", nullable = false, length = 10,unique = true)
	private String shortCode;
	
	@Column(name="created_at", updatable = false)
	@CreationTimestamp
	private LocalDateTime createdAt;
	
	@Column(name = "click_count")
	private Long clickCount ;
	
	
}

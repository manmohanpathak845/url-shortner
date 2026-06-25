package com.url.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.url.entity.UrlMapping;
import java.util.List;


@Repository
public interface UrlRepository extends JpaRepository<UrlMapping, Long> {

	boolean existsByShortCode(String shortCode);
	
	Optional<UrlMapping> findByShortCode(String shortCode);
	
}

package com.urlshortner.shortner_service.service;

import com.urlshortner.shortner_service.entity.UrlMapping;
import com.urlshortner.shortner_service.repository.UrlMappingRepository;
import org.springframework.stereotype.Service;

@Service
public class UrlShortnerService {
    
    private final UrlMappingRepository repository;
    private final Base62Encoder base62encoder;

    public UrlShortnerService(UrlMappingRepository repository, Base62Encoder base62encoder){
        this.repository = repository;
        this.base62encoder = base62encoder;
    }

    public String createShortUrl(String longUrl) {
        UrlMapping newMapping = new UrlMapping();
        newMapping.setLongUrl(longUrl);
        newMapping.setShortCode("TEMP");

        newMapping = repository.save(newMapping);

        String short
    }

package com.urlshortner.shortner_service.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "url_mappings")
public class UrlMapping{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String shortCode;

    @Column(nullable = false)
    private String longUrl;

    @Column(nullable = true)
    private String userId;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    public UrlMapping() {}

    public UrlMapping(String shortCode, String longUrl, String userId){
        this.shortCode = shortCode;
        this.longUrl = longUrl;
        this.userId = userId;
        this.createdAt = LocalDateTime.now();
    }

    public Long getId() { return id;}
    public void setId(Long id) { this.id = id;}

    public String getShortCode() { return shortCode; }
    public void setShortCode(String shortCode) { this.shortCode = shortCode; }

    public String getLongUrl() {return longUrl; }
    public void setLongUrl(String longUrl) { this.longUrl = longUrl; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

}


    
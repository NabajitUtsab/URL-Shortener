package com.example.URL_Shortener.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "url_table")
@Builder
public class Url {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false,comment = "Url is not unique,please try again")
    private String originalUrl;

    @Column(unique = true, nullable = false , length = 10)
    private String shortenUrl;

    @Column(unique = true, name = "created_at")
    private LocalDateTime createdAt;

    @Column(unique = true, name = "expires_at")
    private LocalDateTime expiresAt;
}

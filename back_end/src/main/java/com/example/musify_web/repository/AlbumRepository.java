package com.example.musify_web.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.example.musify_web.document.Album;

public interface AlbumRepository extends MongoRepository<Album, String> {
    
}

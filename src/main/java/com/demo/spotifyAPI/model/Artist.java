package com.demo.spotifyAPI.model;

public record Artist(
        Integer artistId,
        Integer followers,
        String href,
        String spotifyId,
        String images,
        String name,
        Integer popularity
) {}
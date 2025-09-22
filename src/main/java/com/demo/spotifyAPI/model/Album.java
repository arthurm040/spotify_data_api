package com.demo.spotifyAPI.model;

public record Album(
        Integer albumId,
        String albumName,
        String spotifyId,
        String albumType,
        String images,
        String releaseDate,
        Integer totalTracks,
        String href
) {}

package com.demo.spotifyAPI.model;

public record Track(
        Integer trackId,
        String trackName,
        Integer albumId,
        String trackUri
) {}
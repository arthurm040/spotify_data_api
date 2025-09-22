package com.demo.spotifyAPI.model;

public record ArtistsOnTrack(
        Integer artistsOnTrackId,
        Integer trackId,
        Integer artistId,
        String trackName,
        Integer isFeature
) {}
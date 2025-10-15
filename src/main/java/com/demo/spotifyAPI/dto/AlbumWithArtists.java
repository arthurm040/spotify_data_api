package com.demo.spotifyAPI.dto;

import java.util.List;

public record AlbumWithArtists(
    String name,
    String albumType,
    List<AlbumImage> images,
    String releaseDate,
    Integer totalTracks,
    String href,
    List<String> artistNames) {}

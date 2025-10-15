package com.demo.spotifyAPI.dto;

import java.util.List;
import java.util.Set;

public record CoalescedArtist(
    String name,
    Long totalFollowers,
    Integer maxPopularity,
    List<String> images,
    List<String> combinedSpotifyIds,
    Set<String> allGenres,
    Set<String> allAlbums,
    Set<String> allTracks) {}

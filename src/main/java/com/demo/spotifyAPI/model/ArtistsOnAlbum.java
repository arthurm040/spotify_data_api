package com.demo.spotifyAPI.model;

public record ArtistsOnAlbum(
        Integer artistsOnAlbumId,
        Integer albumId,
        Integer artistId,
        String albumName
) {}
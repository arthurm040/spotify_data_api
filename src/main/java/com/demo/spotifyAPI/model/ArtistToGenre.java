package com.demo.spotifyAPI.model;

public record ArtistToGenre(
        Integer artistToGenreId,
        Integer artistId,
        Integer genreId,
        String genreName
) {}
package com.demo.spotifyAPI.model;

public record Stream(
        Integer streamId,
        Integer trackId,
        Integer secondsPlayed,
        String timestamp,
        String trackName
) {}
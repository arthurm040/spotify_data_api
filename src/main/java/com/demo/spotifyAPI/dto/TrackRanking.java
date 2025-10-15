package com.demo.spotifyAPI.dto;

public record TrackRanking(
    String trackName, Long streamCount, String albumName, java.util.List<String> artists) {}

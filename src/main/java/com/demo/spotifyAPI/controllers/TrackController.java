package com.demo.spotifyAPI.controllers;

import com.demo.spotifyAPI.dto.TrackWithDetails;
import com.demo.spotifyAPI.services.TrackService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Tracks", description = "Tracks API")
@RestController
public class TrackController {
  @Autowired private TrackService trackService;

  @GetMapping("/tracks")
  public Page<TrackWithDetails> getTracksWithDetails(
      @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "20") int size) {
    return trackService.getTracksWithDetails(page, size);
  }

  @GetMapping("/tracks/{name}")
  public TrackWithDetails getTrack(@PathVariable String name) {
    return trackService.getTrackByName(name);
  }
}

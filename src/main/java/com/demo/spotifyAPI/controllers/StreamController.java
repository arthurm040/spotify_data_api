package com.demo.spotifyAPI.controllers;

import com.demo.spotifyAPI.dto.TrackRanking;
import com.demo.spotifyAPI.services.StreamService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Stream", description = "Stream API")
@RestController
public class StreamController {
  @Autowired private StreamService streamService;

  @GetMapping("/top-tracks")
  public Page<TrackRanking> getTopTracks() {
    return streamService.getTopStreamedTracks(20);
  }
}

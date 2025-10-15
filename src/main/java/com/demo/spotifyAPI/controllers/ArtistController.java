package com.demo.spotifyAPI.controllers;

import com.demo.spotifyAPI.dto.ArtistRanking;
import com.demo.spotifyAPI.dto.CoalescedArtist;
import com.demo.spotifyAPI.model.Album;
import com.demo.spotifyAPI.model.Track;
import com.demo.spotifyAPI.services.ArtistService;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Artists", description = "Artists API")
@RestController
public class ArtistController {
  @Autowired private ArtistService artistService;

  @GetMapping("/artists")
  public List<String> getAllArtists() {
    return artistService.getAllArtistsName();
  }

  @GetMapping("/artists/{name}")
  public CoalescedArtist getArtistByName(@PathVariable String name) {
    return artistService.getArtistByName(name);
  }

  @GetMapping("/artists/{name}/albums")
  public List<Album> getArtistAlbums(@PathVariable String name) {
    return artistService.getAlbumsByArtistName(name);
  }

  @GetMapping("/artists/{name}/tracks")
  public List<Track> getArtistTracks(@PathVariable String name) {
    return artistService.getTracksByArtistName(name);
  }

  @GetMapping("/top-artists")
  public Page<ArtistRanking> getTopArtists(
      @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "20") int size) {
    return artistService.getTopStreamedArtists(page, size);
  }
}

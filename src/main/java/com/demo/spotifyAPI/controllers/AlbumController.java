package com.demo.spotifyAPI.controllers;

import com.demo.spotifyAPI.dto.AlbumWithArtists;
import com.demo.spotifyAPI.services.AlbumService;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Albums", description = "Albums API")
@RestController
public class AlbumController {
  @Autowired AlbumService albumService;

  @GetMapping("/albums")
  public List<AlbumWithArtists> getAlbums() {
    return albumService.getAllAlbumsWithArtists();
  }

  @GetMapping("/albums/{name}")
  public AlbumWithArtists getAlbum(@PathVariable String name) {
    return albumService.getAlbumByName(name);
  }

  @GetMapping("/albums/{name}/tracks")
  public List<String> getTracks(@PathVariable String name) {
    return albumService.getTracksByAlbumName(name);
  }
}

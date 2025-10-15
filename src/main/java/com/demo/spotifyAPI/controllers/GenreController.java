package com.demo.spotifyAPI.controllers;

import com.demo.spotifyAPI.services.GenreService;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Genre", description = "Genre API")
@RequiredArgsConstructor
@RestController
public class GenreController {
  @Autowired private GenreService genreService;

  @GetMapping("/genres")
  public List<String> getAllGenres() {
    return genreService.getAllGenres();
  }

  @GetMapping("/genres/{genreName}")
  public List<String> getArtistsByGenre(@PathVariable String genreName) {
    return genreService.getArtistsByGenre(genreName);
  }
}

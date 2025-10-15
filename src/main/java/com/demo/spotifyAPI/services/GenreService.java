package com.demo.spotifyAPI.services;

import com.demo.spotifyAPI.projections.ArtistName;
import com.demo.spotifyAPI.projections.GenreName;
import com.demo.spotifyAPI.repository.ArtistRepository;
import com.demo.spotifyAPI.repository.GenreRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class GenreService {
  @Autowired private GenreRepository genreRepository;
  @Autowired private ArtistRepository artistRepository;

  public List<String> getAllGenres() {
    return genreRepository.findAllProjectedBy().stream().map(GenreName::getName).toList();
  }

  public List<String> getArtistsByGenre(String genreName) {
    return artistRepository.findNameByGenresName(genreName).stream()
        .map(ArtistName::getName)
        .toList();
  }
}

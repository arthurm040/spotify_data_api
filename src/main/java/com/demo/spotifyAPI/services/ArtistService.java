package com.demo.spotifyAPI.services;

import com.demo.spotifyAPI.dto.ArtistRanking;
import com.demo.spotifyAPI.dto.CoalescedArtist;
import com.demo.spotifyAPI.model.Album;
import com.demo.spotifyAPI.model.Artist;
import com.demo.spotifyAPI.model.Genre;
import com.demo.spotifyAPI.model.Track;
import com.demo.spotifyAPI.projections.ArtistName;
import com.demo.spotifyAPI.repository.AlbumRepository;
import com.demo.spotifyAPI.repository.ArtistRepository;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class ArtistService {
  @Autowired private ArtistRepository artistRepository;
  @Autowired private AlbumRepository albumRepository;

  public List<String> getAllArtistsName() {
    return artistRepository.findAllProjectedBy().stream().map(ArtistName::getName).toList();
  }

  public CoalescedArtist getArtistByName(String name) {
    List<Artist> artists = artistRepository.findByNameIgnoreCaseWithAllData(name);
    if (artists.isEmpty()) return null;

    return new CoalescedArtist(
        name,
        artists.stream().mapToLong(Artist::getFollowers).sum(),
        artists.stream().mapToInt(Artist::getPopularity).max().orElse(0),
        artists.stream()
            .map(Artist::getImages)
            .filter(images -> !images.equalsIgnoreCase("[]"))
            .collect(Collectors.toList()),
        artists.stream().map(Artist::getSpotifyId).collect(Collectors.toList()),
        artists.stream()
            .flatMap(a -> a.getGenres().stream().map(Genre::getName))
            .collect(Collectors.toSet()),
        artists.stream()
            .flatMap(
                a ->
                    a.getAlbums().stream()
                        .filter(album -> album.getTotalTracks() > 1)
                        .map(Album::getName))
            .collect(Collectors.toSet()),
        artists.stream()
            .flatMap(a -> a.getAlbums().stream())
            .flatMap(album -> album.getTracks().stream())
            .map(Track::getName)
            .collect(Collectors.toSet()));
  }

  public List<Album> getAlbumsByArtistName(String artistName) {
    return albumRepository.findAlbumsByArtistName(artistName);
  }

  public List<Track> getTracksByArtistName(String artistName) {
    return artistRepository.findTracksByArtistName(artistName);
  }

  public Page<ArtistRanking> getTopStreamedArtists(int page, int size) {
    Pageable pageable = PageRequest.of(page, size);
    return artistRepository.findTopStreamedArtists(pageable);
  }
}

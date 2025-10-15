package com.demo.spotifyAPI.services;

import com.demo.spotifyAPI.dto.AlbumWithArtists;
import com.demo.spotifyAPI.model.Album;
import com.demo.spotifyAPI.model.Track;
import com.demo.spotifyAPI.repository.AlbumRepository;
import com.demo.spotifyAPI.repository.ArtistAlbumRepository;
import com.demo.spotifyAPI.repository.TrackRepository;
import com.demo.spotifyAPI.serializers.ImageListDeserializer;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AlbumService {
  @Autowired private AlbumRepository albumRepository;
  @Autowired private ArtistAlbumRepository artistAlbumRepository;
  @Autowired private TrackRepository trackRepository;

  public List<String> getTracksByAlbumName(String name) {
    Long albumId = albumRepository.findProjectedByName(name).getId();
    return trackRepository.findByAlbumId(albumId).stream().map(Track::getName).toList();
  }

  public AlbumWithArtists getAlbumByName(String name) {
    Optional<Album> optionalAlbum = albumRepository.findByName(name);
    if (optionalAlbum.isEmpty()) {
      return null;
    }
    Album album = optionalAlbum.get();
    Map<Long, List<String>> albumArtists = getArtistsByAlbumIds(List.of(album.getId()));
    return new AlbumWithArtists(
        album.getName(),
        album.getAlbumType(),
        ImageListDeserializer.parseImages(album.getImages()),
        album.getReleaseDate(),
        album.getTotalTracks(),
        album.getHref(),
        albumArtists.getOrDefault(album.getId(), Collections.emptyList()));
  }

  public List<AlbumWithArtists> getAllAlbumsWithArtists() {
    List<Album> albums = albumRepository.findByTotalTracksGreaterThan(1);
    Map<Long, List<String>> albumArtists =
        getArtistsByAlbumIds(albums.stream().map(Album::getId).toList());

    return albums.stream()
        .map(
            album ->
                new AlbumWithArtists(
                    album.getName(),
                    album.getAlbumType(),
                    ImageListDeserializer.parseImages(album.getImages()),
                    album.getReleaseDate(),
                    album.getTotalTracks(),
                    album.getHref(),
                    albumArtists.getOrDefault(album.getId(), Collections.emptyList())))
        .toList();
  }

  private Map<Long, List<String>> getArtistsByAlbumIds(List<Long> albumIds) {
    return artistAlbumRepository.findArtistNamesByAlbumIds(albumIds).stream()
        .collect(
            Collectors.groupingBy(
                result -> (Long) result[0],
                Collectors.mapping(result -> (String) result[1], Collectors.toList())));
  }
}

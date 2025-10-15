package com.demo.spotifyAPI.services;

import com.demo.spotifyAPI.dto.TrackRanking;
import com.demo.spotifyAPI.repository.ArtistAlbumRepository;
import com.demo.spotifyAPI.repository.StreamRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class StreamService {
  @Autowired private StreamRepository streamRepository;

  @Autowired private ArtistAlbumRepository artistAlbumRepository;

  public Page<TrackRanking> getTopStreamedTracks(int limit) {
    Pageable pageable = PageRequest.of(0, limit);
    Page<TrackRanking> topTracks = streamRepository.findTopStreamedTracks(pageable);
    return topTracks.map(
        trackRanking ->
            new TrackRanking(
                trackRanking.trackName(),
                trackRanking.streamCount(),
                trackRanking.albumName(),
                artistAlbumRepository.findArtistNamesByAlbumName(trackRanking.albumName())));
  }
}

package com.demo.spotifyAPI.services;

import com.demo.spotifyAPI.dto.TrackWithDetails;
import com.demo.spotifyAPI.repository.TrackRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class TrackService {
  @Autowired private TrackRepository trackRepository;

  public Page<TrackWithDetails> getTracksWithDetails(int page, int size) {
    Pageable pageable = PageRequest.of(page, size);
    return trackRepository.findTracksWithDetails(pageable);
  }

  public TrackWithDetails getTrackByName(String name) {
    return trackRepository.findTrackWithDetailsByName(name);
  }
}

package com.demo.spotifyAPI.repository;

import com.demo.spotifyAPI.dto.TrackWithDetails;
import com.demo.spotifyAPI.model.Track;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface TrackRepository extends JpaRepository<Track, Long> {
  List<Track> findByAlbumId(Long albumId);

  @Query(
      """
    SELECT DISTINCT new com.demo.spotifyAPI.dto.TrackWithDetails(
        t.name,
        t.album.name,
        aa.artist.name
    )
    FROM Track t
    JOIN t.album a
    JOIN ArtistAlbum aa ON aa.album = a
    """)
  Page<TrackWithDetails> findTracksWithDetails(Pageable pageable);

  @Query(
      """
    SELECT Distinct new com.demo.spotifyAPI.dto.TrackWithDetails(
        t.name,
        t.album.name,
        aa.artist.name
    )
    FROM Track t
    JOIN t.album a
    JOIN ArtistAlbum aa ON aa.album = a
    JOIN Stream s ON s.track = t
    WHERE t.name = :name
    ORDER BY s.id ASC
    LIMIT 1
    """)
  TrackWithDetails findTrackWithDetailsByName(String name);
}

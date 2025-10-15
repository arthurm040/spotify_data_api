package com.demo.spotifyAPI.repository;

import com.demo.spotifyAPI.dto.TrackRanking;
import com.demo.spotifyAPI.model.Stream;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface StreamRepository extends JpaRepository<Stream, Long> {
  @Query(
      """
        SELECT new com.demo.spotifyAPI.dto.TrackRanking(
            t.name,
            COUNT(s.id),
            t.album.name,
            null
        )
        FROM Stream s
        JOIN s.track t
        GROUP BY t.id, t.name, t.album.name
        ORDER BY COUNT(s.id) DESC
        """)
  Page<TrackRanking> findTopStreamedTracks(Pageable pageable);
}

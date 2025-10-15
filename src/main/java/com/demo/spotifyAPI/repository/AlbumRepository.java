package com.demo.spotifyAPI.repository;

import com.demo.spotifyAPI.model.Album;
import com.demo.spotifyAPI.projections.AlbumName;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface AlbumRepository extends JpaRepository<Album, Long> {

  List<Album> findByTotalTracksGreaterThan(Integer tracks);

  Optional<Album> findByName(String name);

  AlbumName findProjectedByName(String name);

  @Query(
      "SELECT DISTINCT al FROM Artist a JOIN a.albums al WHERE LOWER(a.name) = LOWER(:artistName) AND al.totalTracks > 1")
  List<Album> findAlbumsByArtistName(@Param("artistName") String artistName);
}

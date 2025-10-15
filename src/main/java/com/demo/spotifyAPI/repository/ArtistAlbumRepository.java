package com.demo.spotifyAPI.repository;

import com.demo.spotifyAPI.model.ArtistAlbum;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ArtistAlbumRepository extends JpaRepository<ArtistAlbum, Long> {
  @Query("SELECT aa.album.id, aa.artist.name FROM ArtistAlbum aa WHERE aa.album.id IN :albumIds")
  List<Object[]> findArtistNamesByAlbumIds(@Param("albumIds") List<Long> albumIds);

  @Query("SELECT aa.artist.name FROM ArtistAlbum aa WHERE aa.album.name = :albumName")
  List<String> findArtistNamesByAlbumName(@Param("albumName") String albumName);
}

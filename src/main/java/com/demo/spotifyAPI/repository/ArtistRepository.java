package com.demo.spotifyAPI.repository;

import com.demo.spotifyAPI.dto.ArtistRanking;
import com.demo.spotifyAPI.model.Artist;
import com.demo.spotifyAPI.model.Track;
import com.demo.spotifyAPI.projections.ArtistName;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ArtistRepository extends JpaRepository<Artist, Long> {
  List<ArtistName> findNameByGenresName(String genreName);

  List<ArtistName> findAllProjectedBy();

  @Query(
      "SELECT DISTINCT t FROM Artist a JOIN a.albums al JOIN al.tracks t WHERE LOWER(a.name) = LOWER(:artistName)")
  List<Track> findTracksByArtistName(@Param("artistName") String artistName);

  @Query(
      "SELECT DISTINCT a FROM Artist a "
          + "LEFT JOIN FETCH a.genres "
          + "LEFT JOIN FETCH a.albums al "
          + "LEFT JOIN FETCH al.tracks "
          + "WHERE LOWER(a.name) = LOWER(:name)")
  List<Artist> findByNameIgnoreCaseWithAllData(@Param("name") String name);

  @Query(
      """
      SELECT new com.demo.spotifyAPI.dto.ArtistRanking(
          aa.artist.name,
          COUNT(s.id)
      )
      FROM Stream s
      JOIN s.track t
      JOIN ArtistAlbum aa ON aa.album.id = t.album.id
      GROUP BY aa.artist.id, aa.artist.name
      ORDER BY COUNT(s.id) DESC
      """)
  Page<ArtistRanking> findTopStreamedArtists(Pageable pageable);
}

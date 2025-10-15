package com.demo.spotifyAPI.repository;

import com.demo.spotifyAPI.model.Genre;
import com.demo.spotifyAPI.projections.GenreName;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GenreRepository extends JpaRepository<Genre, Long> {
  List<GenreName> findAllProjectedBy();

  List<GenreName> findNameByOrderByName();

  List<GenreName> findNameByNameContaining(String keyword);
}

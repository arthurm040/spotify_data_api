package com.demo.spotifyAPI.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "artists")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Artist {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "artist_id")
  @JsonIgnore
  private Long id;

  private String name;
  private Integer followers;
  private Integer popularity;

  @Column(name = "spotify_id")
  private String spotifyId;

  private String href;
  private String images;

  @ManyToMany
  @JoinTable(
      name = "artist_to_genre",
      joinColumns = @JoinColumn(name = "artist_id"),
      inverseJoinColumns = @JoinColumn(name = "genre_id"))
  private Set<Genre> genres = new HashSet<>();

  @ManyToMany
  @JoinTable(
      name = "artists_on_album",
      joinColumns = @JoinColumn(name = "artist_id"),
      inverseJoinColumns = @JoinColumn(name = "album_id"))
  private Set<Album> albums = new HashSet<>();
}

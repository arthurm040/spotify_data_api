package com.demo.spotifyAPI.model;

import com.demo.spotifyAPI.dto.AlbumImage;
import com.demo.spotifyAPI.serializers.ImageListDeserializer;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "albums")
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Album {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "album_id")
  @JsonIgnore
  private Long id;

  @Column(name = "album_name")
  private String name;

  @Column(name = "spotify_id")
  private String spotifyId;

  @Column(name = "album_type")
  private String albumType;

  @Column(name = "images")
  private String images;

  public List<AlbumImage> getParsedImages() {
    return ImageListDeserializer.parseImages(images);
  }

  @Column(name = "release_date")
  private String releaseDate;

  @Column(name = "total_tracks")
  private Integer totalTracks;

  private String href;

  @JsonIgnore
  @OneToMany(mappedBy = "album")
  private Set<Track> tracks = new HashSet<>();

  //  @ManyToMany(mappedBy = "albums")
  //  private Set<Artist> artists = new HashSet<>();
}

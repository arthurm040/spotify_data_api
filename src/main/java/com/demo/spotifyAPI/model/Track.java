package com.demo.spotifyAPI.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "tracks")
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Track {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "track_id")
  @JsonIgnore
  private Long id;

  @Column(name = "track_name")
  private String name;

  @Column(name = "track_uri")
  private String trackUri;

  @JsonIgnore
  @ManyToOne
  @JoinColumn(name = "album_id")
  private Album album;
}

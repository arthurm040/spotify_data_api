package com.demo.spotifyAPI.model;

import jakarta.persistence.*;

@Entity
@Table(name = "artists_on_track")
public class ArtistTrack {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "artists_on_track_id")
  private Long id;

  @ManyToOne
  @JoinColumn(name = "artist_id")
  private Artist artist;

  @ManyToOne
  @JoinColumn(name = "track_id")
  private Track track;

  @Column(name = "is_feature")
  private Boolean isFeature;
}

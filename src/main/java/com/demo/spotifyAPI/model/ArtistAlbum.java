package com.demo.spotifyAPI.model;

import jakarta.persistence.*;

@Entity
@Table(name = "artists_on_album")
public class ArtistAlbum {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "artists_on_album_id")
  private Long id;

  @ManyToOne
  @JoinColumn(name = "artist_id")
  private Artist artist;

  @ManyToOne
  @JoinColumn(name = "album_id")
  private Album album;
}

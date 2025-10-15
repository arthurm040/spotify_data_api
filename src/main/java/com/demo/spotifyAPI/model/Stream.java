package com.demo.spotifyAPI.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
@Table(name = "streams")
public class Stream {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "stream_id")
  @JsonIgnore
  private Long id;

  @JsonIgnore
  @ManyToOne
  @JoinColumn(name = "track_id")
  private Track track;

  @Column(name = "seconds_played")
  private Integer secondsPlayed;

  private String timestamp;
}

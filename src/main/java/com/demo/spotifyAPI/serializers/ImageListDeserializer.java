package com.demo.spotifyAPI.serializers;

import com.demo.spotifyAPI.dto.AlbumImage;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.util.Collections;
import java.util.List;

public class ImageListDeserializer extends JsonDeserializer<List<AlbumImage>> {

  public static List<AlbumImage> parseImages(String jsonString) {
    if (jsonString == null || jsonString.equals("[]") || jsonString.trim().isEmpty()) {
      return Collections.emptyList();
    }

    try {
      ObjectMapper mapper = new ObjectMapper();
      return mapper.readValue(jsonString, new TypeReference<List<AlbumImage>>() {});
    } catch (Exception e) {
      return Collections.emptyList();
    }
  }

  @Override
  public List<AlbumImage> deserialize(JsonParser parser, DeserializationContext context)
      throws IOException {
    return parseImages(parser.getValueAsString());
  }
}

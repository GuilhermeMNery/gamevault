package com.gamevault.api;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.gamevault.model.Genre;
import com.gamevault.model.Platform;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@JsonIgnoreProperties(ignoreUnknown = true)
public record RawgGameDTO(String name, Integer metacritic, Double rating, List<RawgEntitiesPlatform> platforms, Set<RawgGenreDTO> genres)  {
    public Set<Genre> DtoToGenre(Set<RawgGenreDTO> rawgGenreDTO) {
        Set<Genre> genres = new HashSet<>();
        Genre genre = Genre.ACTION;
        for (RawgGenreDTO dto : rawgGenreDTO) {
            genre = genre.idToGenre(dto.id());
            genres.add(genre);
        }
        return genres;
    }

}

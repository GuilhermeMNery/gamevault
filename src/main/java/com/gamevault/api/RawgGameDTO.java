package com.gamevault.api;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.gamevault.model.Genre;
import com.gamevault.model.Platforms;

import java.util.HashSet;
import java.util.Set;

@JsonIgnoreProperties(ignoreUnknown = true)
public record RawgGameDTO(String name, Integer metacritic, Double rating,  Set<Platforms> platforms, Set<RawgGenreDTO> genres)  {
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

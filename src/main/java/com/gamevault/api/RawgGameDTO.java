package com.gamevault.api;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.gamevault.model.Genre;
import com.gamevault.model.Platforms;

import java.util.Set;

@JsonIgnoreProperties(ignoreUnknown = true)
public record RawgGameDTO(String name, Integer metacritic, Double rating,  Set<Platforms> platforms, Set<RawgGenreDTO> genres)  {

}

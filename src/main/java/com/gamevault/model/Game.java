package com.gamevault.model;

import com.gamevault.api.RawgGameDTO;
import com.gamevault.api.RawgGenreDTO;

import java.util.Set;

public class Game {
    private String name;
    private Set<Platforms> platforms;
    private int metacritic;
    private Double rating;
    private Set<Genre> genres;

    @Override
    public String toString() {
        return "Game{" +
                "name='" + name + '\'' +
                ", platforms=" + platforms +
                ", metacritic=" + metacritic +
                ", rating=" + rating +
                ", genres=" + genres +
                '}';
    }

    public Game(RawgGameDTO rawgGameDTO) {
        this.name = rawgGameDTO.name();
        this.platforms = rawgGameDTO.platforms();
        this.genres = rawgGameDTO.DtoToGenre(rawgGameDTO.genres());
        if (rawgGameDTO.metacritic() == null) {
            this.metacritic = 0;
        }  else {
            this.metacritic = rawgGameDTO.metacritic();
        }
        if (rawgGameDTO.rating() == null) {
            this.rating = 0.0;
        } else  {
            this.rating = rawgGameDTO.rating();
        }

    }
}


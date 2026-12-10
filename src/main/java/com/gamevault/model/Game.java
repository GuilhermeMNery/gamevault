package com.gamevault.model;

import com.gamevault.api.RawgEntitiesPlatform;
import com.gamevault.api.RawgGameDTO;

import java.util.List;
import java.util.Set;

public class Game {
    private String name;
    private List<RawgEntitiesPlatform> platforms;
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

    public Double getRating() {
        return rating;
    }

    public String getName() {
        return name;
    }

    public List<RawgEntitiesPlatform> getPlatforms() {
        return platforms;
    }

    public int getMetacritic() {
        return metacritic;
    }

    public Set<Genre> getGenres() {
        return genres;
    }

    public Game(RawgGameDTO rawgGameDTO) {
        this.name = rawgGameDTO.name();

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
        if (rawgGameDTO.platforms() == null) {
            this.platforms = List.of();
        } else {
            this.platforms = rawgGameDTO.platforms();
        }

    }
}


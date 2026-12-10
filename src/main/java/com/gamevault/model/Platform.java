package com.gamevault.model;


public class Platform {
    String name;
    String slug;
    Long id;

    public Platform(String name, String slug, Long id) {
        this.name = name;
        this.slug = slug;
        this.id = id;
    }
    @Override
    public String toString() {
        return "Platform{" +
                "name='" + name + '\'' +
                ", slug='" + slug + '\'' +
                ", id=" + id +
                '}';
    }
}

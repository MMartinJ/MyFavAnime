package com.practicafinal.MyFavAnime;

import java.io.Serializable;

public class Peli implements Serializable {


    String image_url;
    String title;
    String airing;
    String type;
    Integer episodes;
    Float score;
    String synopsis;

    public Peli(String image_url, String title, String airing, String type, Integer episodes, Float score, String synopsis) {
        this.image_url = image_url;
        this.title = title;
        this.airing = airing;
        this.type = type;
        this.episodes = episodes;
        this.score = score;
        this.synopsis = synopsis;

    }

    public String getImage_url() {
        return image_url;
    }

    public void setImage_url(String image_url) {
        this.image_url = image_url;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAiring() {
        return airing;
    }

    public void setAiring(String airing) {
        this.airing = airing;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Integer getEpisodes() {
        return episodes;
    }

    public void setEpisodes(Integer episodes) {
        this.episodes = episodes;
    }

    public Float getScore() {
        return score;
    }

    public void setScore(Float score) {
        this.score = score;
    }

    public String getSynopsis() {
        return synopsis;
    }

    public void setSynopsis(String synopsis) {
        this.synopsis = synopsis;
    }
}

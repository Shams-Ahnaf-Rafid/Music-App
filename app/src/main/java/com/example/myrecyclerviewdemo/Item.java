package com.example.myrecyclerviewdemo;

public class Item {

    String name;
    String artist;
    int image;
    String data;

    public Item(String name, String artist, int image, String data) {
        this.name = name;
        this.artist = artist;
        this.image = image;
        this.data = data;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getArtist() {
        return artist;
    }

    public void setArtist(String artist) {
        this.artist = artist;
    }

    public int getImage() {
        return image;
    }

    public void setImage(int image) {
        this.image = image;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }
}

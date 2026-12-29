package com.TimoteoXavier.AudioManager.models;

public class Music extends Audio {

    private String artist;
    private String album;

    public String getArtist() {
        return artist;
    }

    public void setArtist(String artist) {
        this.artist = artist;
    }

    public String getAlbum() {
        return album;
    }

    public void setAlbum(String album) {
        this.album = album;
    }

    @Override
    public double getScore() {
        if (this.getReproduction() >= 450) {
            return 10;
        } else {
            return 7;
        }
    }
}

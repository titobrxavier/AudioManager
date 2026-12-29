package com.TimoteoXavier.AudioManager.models;

public class Podcast extends Audio {

    private String pdcName;
    private int episodeNumber;

    public String getPdcName() {
        return pdcName;
    }

    public void setPdcName(String pdcName) {
        this.pdcName = pdcName;
    }

    public int getEpisodeNumber() {
        return episodeNumber;
    }

    public void setEpisodeNumber(int episodeNumber) {
        this.episodeNumber = episodeNumber;
    }
}

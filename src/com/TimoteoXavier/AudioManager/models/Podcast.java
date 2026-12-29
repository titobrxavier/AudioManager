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

    @Override
    public double getScore(){
        if (this.getReproduction() <= this.getLikes()*2){
            return 10;
        } else  if (this.getReproduction() <= this.getLikes()*3){
            return 8;
        } else  if (this.getReproduction() <= this.getLikes()*4){
            return 5;
        } else  if (this.getLikes() == 0){
            return 0;
        } else

        return 0;
    }
}

package com.TimoteoXavier.AudioManager.models;

public class Audio {

    private String name;
    private int time;
    private int reproduction = 0;
    private int likes = 0;
    private int score;
    private int shares = 0;

    public int getReproduction() {
        return reproduction;
    }

    public void reproduce(){
       this.reproduction ++;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getTime() {
        return time;
    }

    public void setTime(int time) {
        this.time = time;
    }

    public int getLikes() {
        return likes;
    }

    public void like (){
        this.likes++;
    }

    public double getScore() {
        return score;
    }

    public void setScore(int scores) {
        this.score = scores;
    }

    public int getShares() {
        return shares;
    }

    public void share() {
        this.shares++;
    }
}

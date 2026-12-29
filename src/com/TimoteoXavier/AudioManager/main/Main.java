package com.TimoteoXavier.AudioManager.main;

import com.TimoteoXavier.AudioManager.models.Favorites;
import com.TimoteoXavier.AudioManager.models.Music;
import com.TimoteoXavier.AudioManager.models.Podcast;

public class Main {
    public static void main(String[] args) {

        System.out.println("Welcome to AudioManager v.0.1");

        Music tls = new Music();
        Podcast race = new Podcast();

        tls.setAlbum("The Last Stand");
        tls.setArtist("Sabaton");
        tls.setName("The Last Stand");
        tls.setTime(4);

        race.setName("Why has it taken 73 years for another italian F1 champion?");
        race.setPdcName("The Race Rewind F1 Podcast");
        race.setTime(46);
        race.setEpisodeNumber(52);


        for(int i = 0; i < 3500; i++){
            tls.reproduce();
        }

        for(int i = 0; i < 200; i++){
            tls.like();
        }

        for(int i = 0; i < 113; i++){
            tls.share();
        }


        for(int i = 0; i < 136; i++){
            race.reproduce();
        }

        for(int i = 0; i < 40; i++){
            race.like();
        }

        for(int i = 0; i < 14; i++){
            race.share();
        }

        Favorites fav = new Favorites();

        fav.include(tls);
        fav.include(race);




    }
}
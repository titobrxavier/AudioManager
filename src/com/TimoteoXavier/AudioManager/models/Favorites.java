package com.TimoteoXavier.AudioManager.models;

public class Favorites {

    public void include(Audio audio){
        if(audio.getScore() >= 8){
            System.out.println(audio.getName() + " has the highest score!");
        }
        else{
            System.out.println("That's a great pick for later!");
        }

    }
}

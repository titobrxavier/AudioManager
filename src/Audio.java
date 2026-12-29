public class Audio {

    private String name;
    private int time;
    private int reproduction = 0;
    private int likes = 0;
    private double scores;
    private int shares = 0;

    public int getReproduction() {
        return reproduction;
    }

    public void reproduce(){
       reproduction ++;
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
        likes++;
    }

    public double getScores() {
        return scores;
    }

    public void setScores(double scores) {
        this.scores = scores;
    }

    public int getShares() {
        return shares;
    }

    public void share() {
        shares++;
    }
}

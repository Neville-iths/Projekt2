public class Player {

    private String name;
    private  int points;

    public Player (String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }
    public int getPoints() {
        return points;
    } 
    public void setPoints (int points) {
        this.points = points;
        //För att testa poäng, behövs inte i spelet (tror jag)
    }                                       
    public void increaseScore() {
        points++;     //Kan användas för att visa Totalpoäng och antal rätta svar: t.ex. 
    }                                               
}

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

    }                                       //För att testa poäng, behövs inte i spelet.
    public void increaseScore() {
        points++;

    }
    
    public static void main(String[] args) {

        Player spelare = new Player("Gamer");
        spelare.setPoints(10);
        spelare.increaseScore();

        System.out.println(spelare.getName());   
        System.out.println(spelare.getPoints()); 
    }                                               //Test

}

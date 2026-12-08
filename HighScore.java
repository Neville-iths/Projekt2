import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;
public class HighScore {

    
    // Skapar en ArrayList som sparar Player objekt.
    ArrayList<Player> players = new ArrayList<>();

    //lägger till spelarens namn och poäng i arraylist
    public void addResult(Player player) {
        players.add(player);
    }
    //sorterar resultat
    // Player::getPoints anger vilken metod som hämtar poängen, och reversed() vänder ordningen från stigande till fallande.
    public  void sortResults() {
        players.sort(Comparator.comparingInt(Player::getPoints).reversed());

    }
    
    // visar resultat i spelet (namn och poäng). Försvinner efter avslutat spel.
    // %-15s vänsterjusterar namnet i en kolumn med minst 15 tecken. %d skriver ut ett heltal. %n gör en radbrytning.
    public void showResults() {
        System.out.println("===> Highscore <===");
         System.out.printf("%-15s %s%n", "Name", "Points");
         System.out.println("----------------------");
        for (Player player : players) {
            System.out.printf("%-15s %d%n",
            player.getName(), player.getPoints());   
        }
    }
    //läser resultat från csv filen
    public void readResults() {
        try (Scanner reader = new Scanner(new File("Highscore.csv"))) {
            while (reader.hasNextLine()) {
            String rad = reader.nextLine();

            String[] delar = rad.split(",");
            Player player = new Player(delar[0]);
            player.setPoints(Integer.parseInt(delar[1]));
            players.add(player);
            }
        } 
        catch (FileNotFoundException e) {
            System.out.println("Filen hittades inte.");
        }
    }
    // sparar resultat i csv fil.
    public void saveResults(Player player) {
        try(FileWriter writer = new FileWriter("Highscore.csv", true)) {
            writer.write(player.getName() + "," + player.getPoints() + System.lineSeparator());    
        }
        catch(FileNotFoundException e) {
            System.out.println("File not found");
        }
        catch(IOException e) {
            System.out.println("Could not write file");
        }
    }
    

}

/*Anrop
HighScore highScore = new HighScore();

highScore.addResult(player);
highScore.sortResults();
highScore.showResults();
hitta fil:
System.out.println(new java.io.File("Highscore.csv").getAbsolutePath());
}

*/  




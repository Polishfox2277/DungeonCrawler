import java.util.ArrayList;
import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
  
    // User Interface -> statystyki , akcje po zrobieniu tego trzeba wprowadzić parser.
    // Generowanie encounterów. Generowanie lokacji? rekurencją???? Generowanie przeciwników. Generowanie przedmiotów. Cheat console???

    // Deklaracje zmiennych
    createGame();
  }

  public static void clearConsole() {
    System.out.print("\033[H\033[2J");
    System.out.flush();
  }

  // Create game function creates the game and will handle the entire logic loop of it calling funciton to excute parts of the game
  public static void createGame(){
    // prerequired declarations for game to work;
    Scanner scanner = new Scanner(System.in);
    Character player = new Character();
    boolean running = true;
    boolean firstBoot = true;
    ArrayList<Room> roomsInDungeon = new ArrayList<>();
    Dungeon dungeon = new Dungeon(roomsInDungeon, "DungeonTest");
    System.out.println("Generating Dungeon . . .");
    System.out.println("Entering.. ");
    Room[][] dungeonMap = dungeon.generateGrid(10,10);
    player.setCurrentDungeon(dungeon);
    // game loop
    while(running){
      // Prompting the user to pick game or debug (Debug is for testing sutff like dungeon gen etc.)
      System.out.println("Pick game mode 1. Play the Game | 2. Debug mode (ONLY FOR TESTING");
      String playerChoice = scanner.nextLine();
      switch (playerChoice) {
          case "1":
            if (firstBoot){
              player.createCharacter();
              firstBoot=false;
              player.generatePlayerVison(dungeon);
              player.updatePlayerMap(dungeon);
              

            }
          while (true){
          clearConsole();
          player.displayInterface();
          System.out.println();
          dungeon.displayGeneratedGrid(dungeonMap); // No Fog of war print
          player.displayPlayerMap(dungeonMap, dungeon);
          player.promptPlayer();
          }  
          case "2":
            break;
          default:
              System.out.println("Something went wrong!");
      }
    }

  }

}
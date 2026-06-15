import java.util.ArrayList;
import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
  
    // User Interface -> statystyki , akcje po zrobieniu tego trzeba wprowadzić parser.
    // Generowanie encounterów. Generowanie lokacji? rekurencją???? Generowanie przeciwników. Generowanie przedmiotów. Cheat console???

    // Deklaracje zmiennych

    Weapon sword = new Weapon("Iron Sword", 50f, "Physical", 10f);

    Item gold = new Item("Gold", 100f);
    Item potion = new Item("Potion", 25f);

    ArrayList<Item> shitLootTable = new ArrayList<>();
    ArrayList<Item> playerInventory = new ArrayList<>();
    playerInventory.add(gold);
    playerInventory.add(gold);
    playerInventory.add(gold);
    playerInventory.add(potion);

    shitLootTable.add(gold);
    shitLootTable.add(potion);
    shitLootTable.add(sword); // Weapon też można dodać, bo Weapon extends Item

    Enemy goblin = new Enemy("Goblin", 30f, 2, sword, shitLootTable);

    Player player = new Player("Player",100f,1,"Knight",playerInventory, sword);
    Combat combat = new Combat(1);
    System.out.println(goblin.getName());
    System.out.println(goblin.getWeapon().getName());
    System.out.println(goblin.getWeapon().getDamage());

    startGame(playerInventory,sword);
  }

  public static void clearConsole() {
    System.out.print("\033[H\033[2J");
    System.out.flush();
}

  // Faktyczna gra
  public static void startGame(ArrayList<Item> playerInventory, Weapon sword){
    Player player = new Player("Player",100f,1,"Knight",playerInventory, sword);
    
    boolean running = true;
    while(running){
      
      System.out.println("1. Debug | 2. Game");

      Scanner scanner = new Scanner(System.in);
      int action = scanner.nextInt();
      clearConsole();
      ArrayList<Room> roomsInDungeon = new ArrayList<>();
      switch (action){

        case 1:
          Dungeon dungeon = new Dungeon(roomsInDungeon, "DungeonTest");
          Room[][] dungeonMap = dungeon.generateGrid(10,10);
          //dungeon.displayAllRooms();
          System.out.println("Generating dungeron . . .");
          dungeon.displayGeneratedGrid(dungeonMap);
          
          
          break;
        case 2:
          break;
        default:
          System.out.println("Wrong input!");
          break;
      }
      
      System.out.println("User Interface here are the following information and choices you can take: \nHP:"+player.getHP()+" Name: "+player.getClass()+" Class: "+player.getClass());
      System.out.println();
      System.out.println("Your current actions are: 1. Open your inventory 2. Look for a fight");

      action = scanner.nextInt();
      clearConsole();
      switch (action){

        case 1:
          // Console.Clear ale w java
          System.out.println("Printing your inventory...");
          for (int i = 0 ; i < playerInventory.size() ; i++){
            // if (playerInventory.get(i).getClass() == Weapon){   // doiplementować check by wypisywało tefy też informacje o takich oprzedmiotach

            // }
            System.out.println("Name: "+playerInventory.get(i).getName() + " Value: "+playerInventory.get(i).getValue());
            break;
          }
        case 2:
          System.out.println("Generating enemy..");
          Enemy genGoblin = new Enemy();
          genGoblin.generateEnemy();
          System.out.println("Data about the enemy: "+genGoblin.getName()+" "+genGoblin.getHP()+" "+genGoblin.getClass());
          break;
        default:
          System.out.println("This input doesn't exist!");
          break;
      }

    }
  }

}
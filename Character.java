
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;


class Character {

  static ArrayList<Item> commonStore = new ArrayList<>();
  static ArrayList<Item> uncommonStore = new ArrayList<>();
  static ArrayList<Item> rareStore = new ArrayList<>();
  
  Weapon basicSword = new Weapon("Basic Sword", 15, 5, "Melee", 10); 
  Armor leatherArmor = new Armor("Leather armor", 15, 10, 6);
  Potion healingPotion = new Potion("Healing Potion", 15, 2, 20.0);

  Weapon shittyKnife = new Weapon("Shity Knife",5, 2, "Melee", 4);

  Armor noArmor = new Armor("None", 0, 0, 0);
  Weapon noWeapon = new Weapon("Fists", 0, 0, "Melee", 0);
  // Core statistics -> talents???? can be based on them?????
  
  // HP -> Level + Endurance + Flat HP + Equipment? / MaxHP

  // Endurance -> HP and Carry capacity
  // Strength -> Melee dmg and requirements for gear?
  // Agility -> Range dmg and dodge chance? base dodge chance?
  // Inteligence -> Magic dmg and magic spells? crit chance?
  // Willpower? -> Some mechanic related to surviving at low hp? / Sanity Mechanic?
  // Luck -> better drops? dodge chance + crit chance (smaller boosts then rest)
  // Charisma? -> Better deals + Talk with humanoid enemies "let me pass"
  
  // EXP
  // Max EXP

  private int[] currentLoaction = {0,0};
  private Dungeon currentDungeon;
  private Room[][] playerDungeonMap;
  private String name;
  private String characterClass;

  private int level = 0;

  private double meleeDMG = 0;
  private double rangedDMG = 0;
  private double magicDMG = 0;

  ArrayList<Item> lootPool = new ArrayList<>();

  private double maxHp=0.0;
  private double hp=0.0;
  private int carryCapacity=20;
  private double dodgeChance=0;
  private double critChance=0;
  private double sneakChance=0;

  private int endurance=0; // Carry capacity + HP
  private int strength=0; // Melee dmg + interakcje + gear requiprements
  private int agility=0; // dodge chance + interakcje + gear requirements + Bow dmg
  private int inteligence=0; // crit chance = interakcje typu "item inspection" + gear requirements
  private int willpower=0; // 
  private int luck=0; // 0.25 hp, 0.25 critchance, gdy generujemy loot w skrzynce / drop to więjsza szansa na lepszy drop, 0.25 dodge chance
  private int charisma=0; // lepsze gadanie z "canTalk=true" encounterami
  
  private double discountPercent = 0.0;

  private int statCap;

  private int mana=0;
  private int maxMana=0;

  private int maxExp=100;
  private int exp=0;

  private int gold=0;

  private Weapon equipedWeapon = noWeapon;
  private ArrayList<Item> inventory = new ArrayList<>();

  private Armor equipedArmor = noArmor;

  

  public Character(String name, double  maxHP, double  hp, int level, int endurance, int strength, int agility, int inteligence, int willpower, int luck, int charisma, int maxExp, int exp){

    this.level = level;
    this.name = name;
    this.hp = hp;

  }

public Character(String name, double  hp, int level) {
    this.name = name;
    this.hp = hp;
    this.maxHp = hp;
    this.level = level;
    // Inicjalizacja domyślnych wartości
    this.maxExp = 100;
    this.exp = 0;
    this.mana = 0;
    this.maxMana = 0;
    this.carryCapacity = 10;
    this.dodgeChance = 0.0f;
    this.critChance = 0.0f;
    this.sneakChance = 0.0f;
    this.inventory = new ArrayList<>();
    this.equipedWeapon = null;
    this.equipedArmor = null;
}

  public Character(){}
  int pointsToSpend = 35;

  void createCharacter(){
    setStatCap(10);
    System.out.println("============== Character creation initiated ===============");
    Scanner scanner = new Scanner(System.in);
    
    System.out.println("Pick your name."); // Nie potrzeba checków bo każde imie jest ok
    String inputedString = scanner.nextLine();
    this.name = inputedString;

    System.out.println("Pick your class from the following list: Knight, Mage, Ranger, Rouge"); // Potrzeba sprawdzić jaki string został podany. Jeśli mamy złą klasę musimy powstrzymać użytkownika
    inputedString = scanner.nextLine(); // Dostępne klasy Knight, Mage, Ranger, Rouge
    inputedString = inputedString.toUpperCase();

    while (true) { 
           if((inputedString.equals("KNIGHT")||inputedString.equals("MAGE")||inputedString.equals("RANGER")||inputedString.equals("ROUGE"))){
            break;
           }
    else{
      System.out.println("This class doesn't exist! Check for a typo");
      inputedString = scanner.nextLine();
      inputedString = inputedString.toUpperCase();
    } 
    }
    this.characterClass = inputedString;
    this.equipStartingPlayer(characterClass);
    // ENDURANCE
    System.out.println("How many points into endurance? you have: "+pointsToSpend+" left.");
    int inputedNumber = scanner.nextInt(); // nie może być większe od stat cap
    while (true) { 
      if (inputedNumber>statCap){
        System.out.println("You can't have more points in this category then "+this.statCap+" please input correct number.");
        inputedNumber = scanner.nextInt();
      }
      else{
        break;
      }
    }

    this.endurance = inputedNumber; // musi zwiększać carry capacity o 5
    this.carryCapacity += 5*this.endurance;
    this.maxHp += this.endurance*5;
    pointsToSpend-=inputedNumber;
    // STRENGTH
    System.out.println("How many points into strength? you have: "+pointsToSpend+" left.");
    inputedNumber = scanner.nextInt(); // Musi zwiększać meleeDMG o 1
    while (true) { 
      if (inputedNumber>statCap){
        System.out.println("You can't have more points in this category then "+this.statCap+" please input correct number.");
        inputedNumber = scanner.nextInt();
      }
      else{
        break;
      }
    }
    this.strength = inputedNumber;
    this.meleeDMG += this.strength;
    pointsToSpend-=inputedNumber;
    // AGILITY
    System.out.println("How many points into agility? you have: "+pointsToSpend+" left.");
    inputedNumber = scanner.nextInt(); // musi zwiększać ranged attack o 1. Zwiększać dodge chance zwiększać dodge chance ale nim dalej tym niej daje (DOIMPLEMENTOWAĆ
    while (true) { 
      if (inputedNumber>statCap){
        System.out.println("You can't have more points in this category then "+this.statCap+" please input correct number.");
        inputedNumber = scanner.nextInt();
      }
      else{
        break;
      }
    }
    this.agility = inputedNumber; //Sneak chance zwiększa
    this.dodgeChance += agility/2;
    this.sneakChance += agility;
    this.rangedDMG += agility;
    pointsToSpend-=inputedNumber;
    // INTELLIGENCE
    System.out.println("How many points into inteligence? you have: "+pointsToSpend+" left."); // 0.5 zwiększa crit chance, Zwiększa mane, zwiększa dmg gdy atakujemy magią
    while (true) { 
      if (inputedNumber>statCap){
        System.out.println("You can't have more points in this category then "+this.statCap+" please input correct number.");
        inputedNumber = scanner.nextInt();
      }
      else{
        break;
      }
    }
    inputedNumber = scanner.nextInt();
    this.inteligence = inputedNumber;
    this.maxMana += this.inteligence*5;
    this.mana += this.maxMana;
    this.critChance += this.inteligence*0.5;
    this.magicDMG += this.inteligence;
    pointsToSpend-=inputedNumber;
    // WILLPOWER
    System.out.println("How many points into willpower? you have: "+pointsToSpend+" left.");
    inputedNumber = scanner.nextInt();
    while (true) { 
      if (inputedNumber>statCap){
        System.out.println("You can't have more points in this category then "+this.statCap+" please input correct number.");
        inputedNumber = scanner.nextInt();
      }
      else{
        break;
      }
    }
    this.willpower = inputedNumber;
    this.critChance += this.willpower*0.25;
    this.meleeDMG += this.willpower*0.25;
    this.rangedDMG += this.willpower*0.25;
    this.magicDMG += this.willpower*0.25;
    this.sneakChance += this.willpower*0.25;
    this.maxHp += this.willpower*0.25;
    pointsToSpend-=inputedNumber;
    // LUCK
    System.out.println("How many points into luck? you have: "+pointsToSpend+" left.");
    inputedNumber = scanner.nextInt();
    while (true) { 
      if (inputedNumber>statCap){
        System.out.println("You can't have more points in this category then "+this.statCap+" please input correct number.");
        inputedNumber = scanner.nextInt();
      }
      else{
        break;
      }
    }
    this.luck = inputedNumber;
    this.critChance += luck;
    this.sneakChance += this.luck*0.25;
    this.maxHp += this.luck*0.25;
    this.dodgeChance += this.luck*0.25;
    pointsToSpend-=inputedNumber;

    System.out.println("How many points into charisma? you have: "+pointsToSpend+" left.");
    inputedNumber = scanner.nextInt();
    while (true) { 
      if (inputedNumber>statCap){
        System.out.println("You can't have more points in this category then "+this.statCap+" please input correct number.");
      }
      else{
        break;
      }
    }
    this.charisma = inputedNumber;
    this.discountPercent = charisma*0.5;
    pointsToSpend-=inputedNumber;

    this.hp = this.maxHp;

  }

  public Room[][] getPlayerDungeonMap(){
    return this.playerDungeonMap;
  }

  public int getLevel(){
    return this.level;
  }
  public void setLevel(int newLevel){
    this.level = newLevel;
  }

  public void setStatCap(int newStatCap){
    this.statCap = newStatCap;
  }

  public String getName() {
    return this.name;
  }

  public double  getHP() {
    return this.hp;
  }

  public double getMeleeDMG(){
    return this.meleeDMG;
  }
  public double getRangedDMG(){
    return this.rangedDMG;
  }
  public double getMagicDMG(){
    return this.magicDMG;
  }

  public void setName(String newName) {
    this.name = newName;
  }

  public void setHP (double newHP) {
    this.hp = newHP;
  }

  public void takeDamage (double takenDamage){
    this.hp -= takenDamage;
  }

  public boolean isAlive(){
    return this.hp > 0f;
  }

  public void setEquipedWeapon(Weapon weapon) {
    this.equipedWeapon = weapon;
  }

  public void setEquipedArmor(Armor armor) {
      this.equipedArmor = armor;
  }

  public Weapon getEquipedWeapon() {
      return this.equipedWeapon;
  }

  public Armor getEquipedArmor() {
      return this.equipedArmor;
  }



  public void displayInterface(){
    System.out.println("=== Player Interface ===");
    System.out.printf("Name: %s | Class: %s | Level: %d | HP: %f/%f | Mana: %d/%d | Exp: %d/%d%n",this.name,this.characterClass,this.level,this.hp,this.maxHp,this.mana,this.maxMana,this.exp,this.maxExp);
    System.out.printf("Endurance: %d | Strength: %d | Agility: %d | Intelligence: %d | Willpower: %d | Luck: %d | Charisma: %d%n",this.endurance,this.strength,this.agility,this.inteligence,this.willpower,this.luck,this.charisma);
    System.out.println();
    System.out.println("Carry capacity "+this.carryCapacity+" | Dodge Chance "+this.dodgeChance+"% "+" | Crit Chance "+this.critChance+"%"+" | Dodge Chance "+this.sneakChance+"%");
    System.out.println("Weapon: "+this.equipedWeapon+"Armor: "+this.equipedArmor);

    
  }

  public void equipStartingPlayer(String playerClass){
    switch (playerClass) { // Each player should get starting resource -> 15 gold, class armor, class weapon, healing potion
        case "KNIGHT":

            this.equipedWeapon = basicSword; 
            this.equipedArmor = leatherArmor;
            this.inventory.add(healingPotion);
            this.gold = 15;
            break;
        case "MAGE":
            break;
        case "RANGER":
            break;
        case "ROUGE":
            break;
        default:
            throw new AssertionError();
    }
  }



  public int[] getPlayerCoordinates(){
    return this.currentLoaction;
  }
  public Dungeon getPlayerDungeon(){
    return this.currentDungeon;
  }
  public void setCurrentDungeon(Dungeon newDungeon){
    this.currentDungeon= newDungeon;
  }
  public void promptPlayer(){
        System.out.println();
    System.out.println("Availible actions to take:\nAcces wiki (1/W) | Acces Inventory (2/I) | Move to another room (3/M) | Loot the current room (4/L)");
    
    // Availible actions
    // If there is an aggresive encounter in the room Player must fight or flee the room
    // -> In combat player can use their inventory, fight, talk, run
    // -> Outside combat player can loot the room, player can walk into another room, player can use their inventory
    // -> At all times player should HAVE acces to the mini wiki to read on stuff. While game mechanics are fully availible straight up
    // -> Information on discoveries should be restricted after finding something

    Scanner scanner = new Scanner(System.in);
    System.out.print(this.name +" Action: ");
    String playerAction = scanner.nextLine();
    playerAction = playerAction.toUpperCase();

    int[][] directions = {{1,0}, {-1,0}, {0,1}, {0,-1}}; // Down, Up, Right, Left
    switch (playerAction){ // TODO, add checks for out of bounds and if its a wall or not
      case "MOVE DOWN":
        this.currentLoaction[0] += directions[0][0];
        this.currentLoaction[1] += directions[0][1];
        updatePlayerMap(currentDungeon);
        break;
      case "MOVE UP":
        this.currentLoaction[0]+=directions[1][0];
        this.currentLoaction[1] += directions[1][1];
        updatePlayerMap(currentDungeon);
        break;
      case "MOVE RIGHT":
        this.currentLoaction[0]+=directions[2][0];
        this.currentLoaction[1]+=directions[2][1];
        updatePlayerMap(currentDungeon);
        break;
      case "MOVE LEFT":
        this.currentLoaction[0]+=directions[3][0];
        this.currentLoaction[1]+=directions[3][1];
        updatePlayerMap(currentDungeon);
        break;
      case "INSPECT":
        inspectRoom(currentDungeon);
        break;
      default:
        System.out.println("Wrong input!");
    }
  }
  public void generatePlayerVison(Dungeon dungeon){
    Room[][] currentMap = dungeon.getCurrentMap();

    if (this.playerDungeonMap == null || 
        this.playerDungeonMap.length != currentMap.length || 
        this.playerDungeonMap[0].length != currentMap[0].length) {
        
        this.playerDungeonMap = new Room[currentMap.length][currentMap[0].length];
    }

    for (int i = 0; i < currentMap.length; i++) {
        for (int j = 0; j < currentMap[i].length; j++) {
            this.playerDungeonMap[i][j] = currentMap[i][j];
        }
    } 

    Room[][] playerVision = dungeon.generatePlayerVision(this.playerDungeonMap);
    this.playerDungeonMap = playerVision;
  }
public void updatePlayerMap(Dungeon dungeon) {
  int x = this.currentLoaction[0];
  int y = this.currentLoaction[1];

  Room enteredRoom = dungeon.getRoomAtCoordinates(this.currentLoaction);
  if (!enteredRoom.checkVisitedStatus()) {
      enteredRoom.setRoomVisted();
      String symbol;
      switch (enteredRoom.getRoomType()) {
          case "Normal":    symbol = "[N]"; break;
          case "Store":     symbol = "[S]"; break;
          case "Boss":      symbol = "[B]"; break;
          case "Tresure":   symbol = "[T]"; break;
          case "Entrence":  symbol = "[E]"; break;
          default:          symbol = "[?]";
      }
    playerDungeonMap[x][y].setRoomDisplay(symbol);
  }
}

  public void displayPlayerMap(Room[][] dungeonMap, Dungeon dungeon){
    Room enteredRoom = dungeon.getRoomAtCoordinates(this.currentLoaction);
    int x = this.currentLoaction[0];
    int y = this.currentLoaction[1];
    for (int i = 0 ; i < dungeonMap.length ; i++){
      for (int j = 0 ; j < dungeonMap[i].length ; j++){
        if (dungeonMap[i][j].equals(dungeonMap[x][y])){
          System.out.print("[*]");
          continue;
        }
        if(dungeonMap[i][j].getRoomDisplay().toString().equals("[?]")){
          System.out.print("[?]");
        }
        else if (dungeonMap[i][j].getRoomDisplay().toString().equals("[N]")){
          System.out.print("[N]");
        }
        else if (dungeonMap[i][j].getRoomDisplay().toString().equals("[S]")){
          System.out.print("[S]");
        }
        else if (dungeonMap[i][j].getRoomDisplay().toString().equals("   ")){
          System.out.print("   ");
        }
        else if (dungeonMap[i][j].getRoomDisplay().toString().equals("[B]")){
          System.out.print("[B]");
        }
        else if (dungeonMap[i][j].getRoomDisplay().toString().equals("[T]")){
          System.out.print("[T]");
        }
        else if (dungeonMap[i][j].getRoomDisplay().toString().equals("[E]")){
          System.out.print("[E]");
        }
      }
      System.out.println();
    }
  }
  public void inspectRoom(Dungeon dungeon){
    Main.clearConsole();
    Scanner scanner = new Scanner(System.in);
    Room enteredRoom = dungeon.getRoomAtCoordinates(this.currentLoaction);
    System.out.println("You are in a room called "+enteredRoom.getRoomName()+ " It's a "+enteredRoom.getRoomType());
    if (enteredRoom.getEntitiesInRoom().isEmpty()){
      System.out.println("There is no on here.");
    }
    else{
      System.out.println("There is, "+enteredRoom.getEntitiesInRoom()+" here..");
      System.out.println("Innitiationg combat..");
      System.out.println("provide any input to continue...");
      scanner.nextLine();
      Combat combat = new Combat();
      combat.basicCombat(this, enteredRoom.getEntitiesInRoom().get(0));
      enteredRoom.getEntitiesInRoom().clear();
    }
    System.out.println("provide any input to continue...");
    
    scanner.nextLine();

    
  }

  public void generateDrop(ArrayList<Item> lootpool){
    Random random = new Random();

    ArrayList<Item> loot= new ArrayList<>();
    for (int i = 0 ; i <= random.nextInt(5) ; i++){
      loot.add(lootpool.get(random.nextInt(lootpool.size())));
    }
    this.lootPool = loot;
  }

  // Enemy Section
  public void generateEnemy(String enemyType){
    if (enemyType.equals("SKELETON")){
     this.setHP(50);
     this.maxHp=this.hp;
     this.meleeDMG=9.0;
     this.magicDMG=2.0;
     this.rangedDMG=9.0;
     this.name="Skelly";
     this.critChance=5.0;

     this.equipedArmor = noArmor;
     this.equipedWeapon = shittyKnife;
    }
  }

}

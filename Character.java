
import java.util.ArrayList;
import java.util.Scanner;


class Character {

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

  private String name;
  private String characterClass;

  private int level;

  private float maxHp;
  private float hp
  ;
  private int carryCapacity;
  private float dodgeChance;
  private float critChance;
  private float sneakChance;

  private int endurance; // Carry capacity + HP
  private int strength; // Melee dmg + interakcje + gear requiprements
  private int agility; // dodge chance + interakcje + gear requirements + Bow dmg
  private int inteligence; // crit chance = interakcje typu "item inspection" + gear requirements
  private int willpower; // 
  private int luck; // 0.25 hp, 0.25 critchance, gdy generujemy loot w skrzynce / drop to więjsza szansa na lepszy drop, 0.25 dodge chance
  private int charisma; // lepsze gadanie z "canTalk=true" encounterami
  private int statCap;

  private int mana;
  private int maxMana;

  private int maxExp;
  private int exp;

  private Weapon equipedWeapon;
  private ArrayList<Item> inventory;

  public Character(String name, float maxHP, float hp, int level, int endurance, int strength, int agility, int inteligence, int willpower, int luck, int charisma, int maxExp, int exp){

    this.level = level;
    this.name = name;
    this.hp = hp;

  }

  public Character(String name, float hp, int level) {
    this.name = name;
    this.hp = hp;
    this.maxHp = hp;
    this.level = level;
  }

  public Character(){}
  int pointsToSpend = 35;

  void createCharacter(){
    setStatCap(10);
    System.out.println("============== Character creation initiated ===============");
    Scanner scanner = new Scanner(System.in);
    
    System.out.println("Pick your name."); // Nie potrzeba checków bo każde imie jest ok
    String imputedString = scanner.nextLine();
    this.name = imputedString;

    System.out.println("Pick your class"); // Potrzeba sprawdzić jaki string został podany. Jeśli mamy złą klasę musimy powstrzymać użytkownika
    imputedString = scanner.nextLine(); // Dostępne klasy Knight, Mage, Ranger, Rouge
    this.characterClass = imputedString;

    System.out.println("How many points into endurance? you have: "+pointsToSpend+" left.");
    int imputedNumber = scanner.nextInt(); // nie może być większe od stat cap
    this.endurance = imputedNumber; // musi zwiększać carry capacity o 5
    pointsToSpend-=imputedNumber;

    System.out.println("How many points into strength? you have: "+pointsToSpend+" left.");
    imputedNumber = scanner.nextInt(); // Musi zwiększać malee dmg o 2 
    this.strength = imputedNumber;
    pointsToSpend-=imputedNumber;

    System.out.println("How many points into agility? you have: "+pointsToSpend+" left.");
    imputedNumber = scanner.nextInt(); // musi zwiększać ranged attack o 2. Zwiększać dodge chance zwiększać dodge chance ale nim dalej tym niej daje (DOIMPLEMENTOWAĆ
    this.agility = imputedNumber; //Sneak chance zwiększa
    pointsToSpend-=imputedNumber;

    System.out.println("How many points into inteligence? you have: "+pointsToSpend+" left."); // 0.5 zwiększa crit chance, Zwiększa mane, zwiększa dmg gdy atakujemy magią
    imputedNumber = scanner.nextInt();
    this.inteligence = imputedNumber;
    pointsToSpend-=imputedNumber;

    System.out.println("How many points into willpower? you have: "+pointsToSpend+" left.");
    imputedNumber = scanner.nextInt();
    this.willpower = imputedNumber;
    pointsToSpend-=imputedNumber;

    System.out.println("How many points into endurance? you have: "+pointsToSpend+" left.");
    imputedNumber = scanner.nextInt();
    this.luck = imputedNumber;
    pointsToSpend-=imputedNumber;

    System.out.println("How many points into endurance? you have: "+pointsToSpend+" left.");
    imputedNumber = scanner.nextInt();
    this.charisma = imputedNumber;
    pointsToSpend-=imputedNumber;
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

  public float getHP() {
    return this.hp;
  }

  public void setName(String newName) {
    this.name = newName;
  }

  public void setHP(float newHP) {
    this.hp = newHP;
  }

  public void takeDamage(float takenDamage){
    this.hp -= takenDamage;
  }

  public boolean isAlive(){
    return this.hp > 0f;
  }
}

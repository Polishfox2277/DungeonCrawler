import java.util.ArrayList;
import java.util.Random;

public class Enemy extends Character {

  private Weapon weapon;
  private ArrayList<Item> lootPool;

  public Enemy(){
    generateEnemy();
  }

  public Enemy(String name, float hp, int level, Weapon weapon, ArrayList<Item> lootPool) {
    super(name, hp, level);
    this.weapon = weapon;
    this.lootPool = lootPool;
  };

  // Generate an enemy option.
  // End goal is to have a pick race -> then stats for it


  public Weapon getWeapon(){
    return this.weapon;
  }
  public void setWeapon(Weapon newWeapon){
    this.weapon = newWeapon;
  }

  public ArrayList<Item> getLoopPool(){
    return this.lootPool;
  }

  public void generateDrop(ArrayList<Item> lootpool){
    Random random = new Random();

    ArrayList<Item> loot= new ArrayList<>();
    for (int i = 0 ; i <= random.nextInt(5) ; i++){
      loot.add(lootpool.get(random.nextInt(lootpool.size())));
    }
    this.lootPool = loot;
  }

  public void generateEnemy(){

    ArrayList<Item> shitLootTable = new ArrayList<>();
    Item gold = new Item("Gold", 100f);
    Item potion = new Item("Potion", 25f);
    Weapon sword = new Weapon("Iron Sword", 50f, "Physical", 10f);

    shitLootTable.add(gold);
    shitLootTable.add(potion);
    shitLootTable.add(sword);

    Random random = new Random();

    String[] enemyNames = {"Green", "Green2", "Green3"};
    int level = random.nextInt(11);
    setLevel(level);

    setHP(getLevel()+10);
    setName(enemyNames[random.nextInt(enemyNames.length)]);
    generateDrop(shitLootTable);
  }

}

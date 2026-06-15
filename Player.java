
import java.util.ArrayList;

public class Player extends Character {

  private String playerClass;
  private ArrayList<Item> playerInventory;
  private Weapon weapon;


  Player(String name, float hp, int level, String playerClass, ArrayList<Item> playerInventory, Weapon weapon) {
    super(name, hp, level);
    this.playerClass = playerClass;
    this.playerInventory = playerInventory;
    this.weapon = weapon;
  };

  public Weapon getWeapon(){
    return this.weapon;
  }

  public void setWeapon(Weapon newWeapon){
    this.weapon = newWeapon;
  }

  public String getPlayerClass(){
    return this.playerClass;
  }
  public ArrayList<Item> getPlayerInventory(){
    return this.playerInventory;
  }

  public void setPlayerLevel(String newPlayerClass){
    this.playerClass = newPlayerClass;
  }

  public void addItem(Item newItem){
    this.playerInventory.add(newItem);
  }
  public void removeItem(int indexOfItemToRemove){
    this.playerInventory.remove(indexOfItemToRemove);
  }

  public void clearItems(){
    this.playerInventory.clear();
  }


}

public class Weapon extends Item{

    private float damage;
    private String type; //Physical, Ranged, Magic

    public Weapon(String name, float value, int weight,String type, float damage){
        super(name,value,weight);
        this.type = type;
        this.damage = damage;

    }

    public String getType(){
        return this.type;
    }
    public float getDamage(){
        return this.damage;
    }
}
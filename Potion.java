public class Potion extends  Item{

    private double healingProperty;
    private int manaRestoreProperty;

    public Potion(String name, double value, int weight, double healingProperty){
        super(name,value,weight);
        this.healingProperty = healingProperty;
    }
    public Potion(String name, double value, int weight, int manaRestoreProperty){
        super(name,value,weight);
        this.manaRestoreProperty = manaRestoreProperty;
    }

    public double getHealingProperty(){
        return this.healingProperty;
    }
    public int getManaRestoreProperty(){
        return this.manaRestoreProperty;
    }

}


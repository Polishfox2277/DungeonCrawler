public class Armor extends Item{

    private double universtalResistance; 

    public Armor(String name, double value, int weight, int universtalResistance){
        super(name,value,weight);
        this.universtalResistance = universtalResistance;
    }

    public double getUniverstalResistance(){
        return universtalResistance;
    }
    public void setUniversalResistance(double newUniverstalResistance){
        this.universtalResistance = newUniverstalResistance;
    }
        

}
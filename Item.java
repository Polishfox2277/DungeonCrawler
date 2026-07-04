class Item {

  private String name;
  private double value;
  private int weight;
  

  public Item(String name, double value, int weight) {
    this.name = name;
    this.value = value;
  }

  public String getName() {
    return this.name;
  }

  public double getValue() {
    return this.value;
  }

  public void setName(String newName) {
    this.name = newName;
  }

  public void setValue(float newValue) {
    this.value = newValue;
  }

  public void setWeight(int newWeight){
    this.weight = newWeight;
  }

  public int getWeight(){
    return this.weight;
  }

  

}

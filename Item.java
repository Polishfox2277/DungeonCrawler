class Item {

  private String name;
  private float value;
  

  public Item(String name, float value) {
    this.name = name;
    this.value = value;
  }

  public String getName() {
    return this.name;
  }

  public float getValue() {
    return this.value;
  }

  public void setName(String newName) {
    this.name = newName;
  }

  public void setValue(float newValue) {
    this.value = newValue;
  }

  

}

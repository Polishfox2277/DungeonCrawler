import java.util.ArrayList;
import java.util.Random;
class Room {
    
    private int roomID = 0;

    private String roomType;
    private String roomName;
    private String roomDescription;
    private ArrayList<Item> roomLoot = new ArrayList<>();
    private ArrayList<Room> connectedRooms = new ArrayList<>();
    
    public Room() {
    }
    

    public void generateRoom(){
        Random random = new Random();

        String[] randomRoomNamesPartOne = {"Wolf's", "Bloody", "Dirty", "Eerie"}; 
        String[] randomRoomNamesPartTwo = {"Den", "Lair", "Room", "Grave"};
        this.roomName = randomRoomNamesPartOne[random.nextInt(randomRoomNamesPartOne.length)]+" "+randomRoomNamesPartTwo[random.nextInt(randomRoomNamesPartOne.length)];

        // Generacja rodzaju pokoju
        int roll = random.nextInt(100);

        if (roll >= 97){ // 4%
            this.roomType = "Tresure";
        }
        else if (roll >= 80){
            this.roomType = "Store";
        }
        else{
            this.roomType = "Normal";
        }

        //this.roomType = random.nextInt(100) < 80 ? "Normal" : "Shop";
        this.roomDescription = "TBA";
        // Room loot brakuje
    }

    
    String getRoomName(){
        return this.roomName;
    }
    String getRoomType(){
        return this.roomType;
    }
    String getRoomDescription(){
        return this.roomDescription;
    }
    int getRoomID(){
        return this.roomID;
    }
    void setRoomID(int newID){
        this.roomID = newID;
    }
    void setRoomType(String newRoomType){
        this.roomType = newRoomType;
    }
    ArrayList<Room> getConnectedRooms() {
        return this.connectedRooms;
    }

}

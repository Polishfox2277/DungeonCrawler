import java.util.ArrayList;
import java.util.Random;
class Room {
    
    private int roomID = 0;

    private String roomType;
    private String roomName;
    private String roomDisplay;
    private String roomDescription;
    private boolean isVisited = false;
    private ArrayList<Item> roomLoot = new ArrayList<>();
    private ArrayList<Room> connectedRooms = new ArrayList<>();
    private ArrayList<Character> entitiesInRoom = new ArrayList<>();
    
    private ArrayList<Item> storeRoomOffer = new ArrayList<>();

    public void setUpStore(){

        // we need to create a trader NPC
        // we need to set up contents of the store
        Random random = new Random();
        int storeInt = random.nextInt(101);
        if (storeInt >= 75){
            //rare
            for (int i = 0 ; i < 5 ; i++){
                this.storeRoomOffer.add(Character.rareStore.get(random.nextInt(Character.rareStore.size())));
            }
        }
        else if (storeInt >= 40){
            // uncommon
            for (int i = 0 ; i < 5 ; i++){
                this.storeRoomOffer.add(Character.rareStore.get(random.nextInt(Character.rareStore.size())));
            }
        }   
        else{
            // common\
            for (int i = 0 ; i < 5 ; i++){
                this.storeRoomOffer.add(Character.rareStore.get(random.nextInt(Character.rareStore.size())));
            }
        }

    }

    public void populateRoom(){
        Character enemyToAdd = new Character();
        enemyToAdd.generateEnemy("SKELETON");
        this.entitiesInRoom.add(enemyToAdd);
    }

    public Room() {
    }
    
    public boolean checkVisitedStatus(){
        return this.isVisited;
    }
    public void setRoomVisted(){
        this.isVisited = true;
    }
    public void setRoomNotVvisited(){
        this.isVisited = false;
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
            this.populateRoom();
        }

        //this.roomType = random.nextInt(100) < 80 ? "Normal" : "Shop";
        this.roomDescription = "TBA";
        // Room loot brakuje
    }

    public ArrayList<Character> getEntitiesInRoom(){
        return this.entitiesInRoom;
    }

    String getRoomDisplay(){
        return this.roomDisplay;
    }
    void setRoomDisplay(String newDisplay){
        this.roomDisplay = newDisplay;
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

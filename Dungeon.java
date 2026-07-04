import java.util.ArrayList;
import java.util.Random;

public class Dungeon {
    private ArrayList<Room> roomsInDungeon;
    private String dungeonName;
    private Room[][] currentMap;
    public Dungeon(ArrayList<Room> roomsInDungeon, String dungeonName) {
        this.roomsInDungeon = roomsInDungeon;
        this.dungeonName = dungeonName;
    }

    Room[][] getCurrentMap(){
        return this.currentMap;
    }

    void generateRooms(int amountOfRooms){
        for (int i = 0 ; i < amountOfRooms ; i++){
            Room room = new Room();
            room.generateRoom();
            roomsInDungeon.add(room);
            room.setRoomID(i);
        }
    }

    Room[][] generateGrid(int xAxis, int yAxis){
        boolean hasStore = false;
        int[][] directions = {
            {1, 0},
            {-1, 0},
            {0, 1},
            {0, -1}
        };
        int[] startingPostion = {0,0};
        int[] currentPosition = {0,0};
        int[] nextPosition = {0,0};

        ArrayList<int[]> generatedRoomsCoordinates = new ArrayList<>();

        Random directionRoll = new Random();
        Room[][] dungeonMap = new Room[xAxis][yAxis];

        for (int i = 0 ; i < xAxis ; i++){
            for (int j = 0 ; j < yAxis ; j++){
                dungeonMap[i][j] = new Room();
                dungeonMap[i][j].setRoomType("Wall");
                //dungeonMap[i][j].generateRoom();
            }
        }

        dungeonMap[0][0].setRoomType("Entrence");
        int amountofRoomsToChange = ((xAxis*yAxis)/2)-1;

        while (amountofRoomsToChange > 0){ // puki są pokoje do zamienienia ze ścian w inne losujemy
            
            int direction = directionRoll.nextInt(4);
            nextPosition[0] = currentPosition[0] + directions[direction][0];
            nextPosition[1] = currentPosition[1] + directions[direction][1]; // zmieniamy kierunek generacji losowo
            if(nextPosition[0] >= xAxis || nextPosition[0] < 0 || nextPosition[1] >= yAxis || nextPosition[1] < 0){ // jeśli walniemy w granice świata nic nie robimy
                continue;
            }
            if (dungeonMap[nextPosition[0]][nextPosition[1]].getRoomType().equals("Wall")) { // weryfikujemy pokój to ściana
                dungeonMap[nextPosition[0]][nextPosition[1]].generateRoom(); // jeśli tak to przerabiamy go na inny
                if (dungeonMap[nextPosition[0]][nextPosition[1]].getRoomType().equals("Store")){ // jeśli wygenerujemy choć jeden sklep to zapisujemy tą informacje
                    hasStore = true;
                }

                generatedRoomsCoordinates.add(new int[]{nextPosition[0], nextPosition[1]});

                amountofRoomsToChange--;
            }
            
            currentPosition[0] = nextPosition[0];
            currentPosition[1] = nextPosition[1]; // teraz znajdulemyy się tutaj            
        }

        // dodanie boosrooma i sklepu (jak nawet jednego nie ma)
        Random randomNumber = new Random();
        if (!hasStore){

            while(true){ // Losujemy losowy normalny pokój JEŚLI nie ma sklepu i zamieniamy go w sklep
                int randomRoomToChangeIndex = randomNumber.nextInt(generatedRoomsCoordinates.size());
                int[] checkingRoom = generatedRoomsCoordinates.get(randomRoomToChangeIndex);
                if (dungeonMap[checkingRoom[0]][checkingRoom[1]].getRoomType().equals("Normal")){
                    dungeonMap[checkingRoom[0]][checkingRoom[1]].setRoomType("Store");
                    break;
                }
            }
        }

        while(true){ // Losujemy losowy normalny pokój i zamieniamy go na boss room
        int randomRoomToChangeIndex = randomNumber.nextInt(generatedRoomsCoordinates.size());
        int[] checkingStoreRoom = generatedRoomsCoordinates.get(randomRoomToChangeIndex);
            if (dungeonMap[checkingStoreRoom[0]][checkingStoreRoom[1]].getRoomType().equals("Normal")){
                dungeonMap[checkingStoreRoom[0]][checkingStoreRoom[1]].setRoomType("Boss");
                break;
            }
        }
        this.currentMap = dungeonMap;
        return dungeonMap;

    }
    void displayGeneratedGrid(Room[][] dungeonMap){
            for (int i = 0 ; i < dungeonMap.length ; i++){
                for (int j = 0 ; j < dungeonMap[i].length ; j++){

                    if(dungeonMap[i][j].getRoomType().toString().equals("Normal") ){
                        System.out.print("[N]");
                    }
                    else if (dungeonMap[i][j].getRoomType().toString().equals("Store")){
                        System.out.print("[S]");
                    }
                    else if (dungeonMap[i][j].getRoomType().toString().equals("Wall")){
                        System.out.print("   ");
                    }
                    else if (dungeonMap[i][j].getRoomType().toString().equals("Boss")){
                        System.out.print("[B]");
                    }
                    else if (dungeonMap[i][j].getRoomType().toString().equals("Tresure")){
                        System.out.print("[T]");
                    }
                    else if (dungeonMap[i][j].getRoomType().toString().equals("Unknown")){ // Doimplenetuać nieznany stan potem typu isVisited
                        System.out.print("[U]");
                    }
                    else if (dungeonMap[i][j].getRoomType().toString().equals("Entrence")){ // Doimplenetuać nieznany stan potem typu isVisited
                        System.out.print("[E]");
                    }
            
                }
                System.out.println();

            }
    }

    public Room playerCoordinatesTranslator(Player player, Room[][] dungeonMap){
        int[] playerCords = player.getPlayerCoordinates();
        Room roomPlayerIsIn = dungeonMap[playerCords[0]][playerCords[1]];
        return roomPlayerIsIn;
    }
    public Room getRoomAtCoordinates(int[] coords){
        Room room = this.currentMap[coords[0]][coords[1]];
        return room;
    }
    public Room[][] generatePlayerVision(Room[][] dungeonMap){
        Room[][] playerDungeonMap = dungeonMap;

            for (int i = 0 ; i < playerDungeonMap.length ; i++){
                for (int j = 0 ; j < playerDungeonMap[i].length ; j++){

                    if(playerDungeonMap[i][j].getRoomType().equals("Normal") ){
                        playerDungeonMap[i][j].setRoomDisplay("[?]");
                    }
                    else if (playerDungeonMap[i][j].getRoomType().equals("Store")){
                        playerDungeonMap[i][j].setRoomDisplay("[?]");
                    }
                    else if (playerDungeonMap[i][j].getRoomType().equals("Wall")){
                        playerDungeonMap[i][j].setRoomDisplay("   ");
                    }
                    else if (playerDungeonMap[i][j].getRoomType().equals("Boss")){
                        playerDungeonMap[i][j].setRoomDisplay("[?]");
                    }
                    else if (playerDungeonMap[i][j].getRoomType().equals("Tresure")){
                        playerDungeonMap[i][j].setRoomDisplay("[?]");
                    }
                    else if (playerDungeonMap[i][j].getRoomType().equals("Unknown")){ // Doimplenetuać nieznany stan potem typu isVisited
                        playerDungeonMap[i][j].setRoomDisplay("[?]");
                    }
                    else if (playerDungeonMap[i][j].getRoomType().equals("Entrence")){ // Doimplenetuać nieznany stan potem typu isVisited
                        playerDungeonMap[i][j].setRoomDisplay("[?]");
                    }
            
                }

            }
            return playerDungeonMap;    
    }

}

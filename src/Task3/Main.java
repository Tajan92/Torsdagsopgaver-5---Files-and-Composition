package Task3;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        /*Room room1 = new Room(2, 1);
        Room room2 = new Room(8, 5);
        Room room3 = new Room(7, 4);
        Room room4 = new Room(5, 3);*/

        ArrayList<Room> collection = new ArrayList<>(List.of
                (new Room(2, 1), new Room(8, 5),
                        new Room(7, 4), new Room(5, 3)));
        /*collection.add(room1);
        collection.add(room2);
        collection.add(room3);
        collection.add(room4);*/

        Building building = new Building(collection, 5);
        System.out.println("Total of lamps: "+countLampsInBuilding(collection));
        System.out.println("Total of windows: "+countWindowsInBuilding(collection));
        System.out.println("Total of rooms: "+countRoomsInBuilding(collection));
        System.out.println("Equal or more rooms than floor: "+isNormal(building));
        }
    static int lamps = 0;
    public static int countLampsInBuilding(ArrayList<Room> collection){

        for (Room room : collection) {
            lamps += room.getNumberOfLamps();
        }
        return lamps;
    }

    static int windows;
    public static int countWindowsInBuilding(ArrayList<Room> collection) {
        for (Room room : collection) {
            windows += room.getNumberOfWindows();
        }
        return windows;
    }
    static int rooms;
    public static int countRoomsInBuilding(ArrayList<Room> collection) {
        for (Room room : collection) {
            rooms += 1;
        }
        return rooms;
    }
    public static boolean isNormal(Building building){
        return building.getNumberOfFloors() <= rooms;
    }

    }


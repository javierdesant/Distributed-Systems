package com.javierdesant.sheet3;

import com.javierdesant.Exercise;

public class HousingExercise implements Exercise {
    public static void main(String[] args) {
        Building b1 = new Building("Apolo");
        Building b2 = new Building("Ares");

        b1.addRoom("Bathroom", 1, 10);
        b1.addRoom("Kitchen", 1, 15);
        b1.addRoom("Living Room", 1, 20);

        b2.addRoom("Office", 2, 30);
        b2.addRoom("Conference Room", 2, 25);

        printBuildingData(b1);
        printBuildingData(b2);

        System.out.println();
        testFind(b1, "Kitchen");
        testFind(b2, "Office");
        testFind(b2, "Spa");

        System.out.println();
        Room test = new Room("Testing Lab", 0, 10);
        printRoomData(test);
        testSetSize(test, 9999);
        printRoomData(test);
        testSetSize(test, 20);
        printRoomData(test);

        System.out.println();
        System.out.println("Total room size: " + calcTotalRoomSize(b1, b2));
    }

    private static int calcTotalRoomSize(Building... buildings) {
        int totalSize = 0;

        for (Building building : buildings) {
            for (Room room : building.getRooms()) {
                totalSize += room.getSize();
            }
        }

        return totalSize;
    }

    private static void printBuildingData(Building building) {
        System.out.println("Building: " + building.getName());
        building.getRooms().forEach(HousingExercise::printRoomData);
    }

    private static void printRoomData(Room room) {
        System.out.println("Room: " + room.getName() +
                ", Floor: " + room.getFloor() +
                ", Size: " + room.getSize());
    }

    private static void testFind(Building building, String roomNameToFind) {
        Room foundRoom = building.findRoomByName(roomNameToFind);
        if (foundRoom != null) {
            System.out.println(" > Found");
            printRoomData(foundRoom);
        } else {
            System.out.println(" > Room " + roomNameToFind + " not found in building " + building.getName());
        }
    }

    private static void testSetSize(Room room, int newSize) {
        room.setSize(newSize);
        System.out.println(" > Size set to " + room.getSize());
    }

    @Override
    public void run() {
        HousingExercise.main(new String[0]);
    }
}
package com.javierdesant.sheet5;

import java.rmi.Naming;
import java.rmi.RemoteException;
import java.util.Collection;

public class BuildingClient {
    public static void main(String[] args) throws Exception {
        if (args.length != 1)
            throw new IllegalArgumentException("Syntax: com.javierdesant.rmi.BuildingClient <hostname>");

        try {
            IBuildingServer server = (IBuildingServer) Naming.lookup
                    ("rmi://" + args[0] + "/myServer");
            server.addRoom("Garage", 1, 40);
            server.setBuilding(1);
            server.addRoom("Living Room", 1, 25);
            server.addRoom("Bedroom", 2, 20);

            System.out.println(server.findRoom("Living Room"));
            System.out.println("Should be null: " + server.findRoom("Garage"));
            System.out.println(server.getRooms());
            System.out.println("index 1: " + server.getName());
            System.out.println("Total size: " + getTotalSize(server.getRooms()));
            server.setBuilding(0);
            System.out.println("index 0: " + server.getName());
            System.out.println("Total size: " + getTotalSize(server.getRooms()));
            server.addRoom("Labyrinth", 1, 4444);
            System.out.print("Added size: ");
            System.out.println(server.findRoom("Labyrinth").getSize());
            System.out.println("Total size: " + getTotalSize(server.getRooms()));
        } catch (Exception e) {
            System.out.println("com.javierdesant.rmi.BuildingClient: " + e.getMessage());
            e.printStackTrace();
        }

    }

    private static int getTotalSize(Collection<Room> rooms) throws RemoteException {
        return rooms.stream()
                .mapToInt(Room::getSize)
                .sum();
    }
}

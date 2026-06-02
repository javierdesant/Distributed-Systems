package com.javierdesant.sheet5;

import java.rmi.Naming;
import java.rmi.RemoteException;
import java.util.Collection;

public class BuildingClient {
    public static void main(String[] args) throws Exception {
        if (args.length != 1)
            throw new IllegalArgumentException("Syntax: com.javierdesant.rmi.BuildingClient <hostname>");

        try {
            IBuilding b1 = (IBuilding) Naming.lookup
                    ("rmi://" + args[0] + "/building1");
            IBuilding b2 = (IBuilding) Naming.lookup
                    ("rmi://" + args[0] + "/building2");
            b1.addRoom("Garage", 1, 40);

            b2.addRoom("Living Room", 1, 25);
            b2.addRoom("Bedroom", 2, 20);

            System.out.println(b1);
            System.out.println(b2);
            System.out.println(b2.findRoom("Living Room"));
            System.out.println("Should be null: " + b2.findRoom("Garage"));
            System.out.println(b2.getRooms());
            System.out.println("index 1: " + b2.getName());
            System.out.println("Total size: " + getTotalSize(b2.getRooms()));

            System.out.println("index 0: " + b1.getName());
            System.out.println("Total size: " + getTotalSize(b1.getRooms()));
            b1.addRoom("Labyrinth", 1, 4444);
            System.out.print("Added size: ");
            System.out.println(b1.findRoom("Labyrinth").getSize());
            System.out.println("Total size: " + getTotalSize(b1.getRooms()));
        } catch (Exception e) {
            System.out.println("com.javierdesant.rmi.BuildingClient: " + e.getMessage());
            e.printStackTrace();
        }

    }

    private static int getTotalSize(Collection<IRoom> rooms) {
        return rooms.stream()
                .mapToInt(iroom -> {
                    try {
                        return iroom.getSize();
                    } catch (RemoteException e) {
                        throw new RuntimeException(e);
                    }
                })
                .sum();
    }
}

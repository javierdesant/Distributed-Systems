package com.javierdesant.sheet5;

import java.rmi.Naming;
import java.rmi.RemoteException;

public class BuildingServer {
    public BuildingServer() throws RemoteException {
    }

    public static void main(String[] args) {

        try {

            Building b1 = new Building("Odysseus");
            b1.addRoom("Living Room", 1, 25);
            b1.addRoom("Bedroom", 2, 20);
            Naming.rebind("building1", b1);
            Building b2 = new Building("Penelope");
            b2.addRoom("Kitchen", 1, 15);
            b2.addRoom("Bathroom", 1, 10);
            Naming.rebind("building2", b2);
            System.out.println("The server is up");

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}

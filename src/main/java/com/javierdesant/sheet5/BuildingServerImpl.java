package com.javierdesant.sheet5;

import java.rmi.Naming;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class BuildingServerImpl extends UnicastRemoteObject implements IBuildingServer {
    private final List<Building> buildings;
    private int index;

    public BuildingServerImpl() throws RemoteException {
        this.buildings = new ArrayList<>();
        Building b1 = new Building("Odysseus");
        b1.addRoom("Living Room", 1, 25);
        b1.addRoom("Bedroom", 2, 20);
        Building b2 = new Building("Penelope");
        b2.addRoom("Kitchen", 1, 15);
        b2.addRoom("Bathroom", 1, 10);
        buildings.add(b1);
        buildings.add(b2);
        this.index = 0;
    }

    public static void main(String[] args) {

        try {
            BuildingServerImpl server = new BuildingServerImpl();
            Naming.rebind("myServer", server);
            System.out.println("The server is up");

        } catch (Exception e) {
            System.out.println("com.javierdesant.rmi.BuildingServerImpl: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @Override
    public void setBuilding(int index) throws RemoteException {
        if (index >= buildings.size() || index < 0) {
            throw new RemoteException("Building index out of range");
        }
        this.index = index;
    }

    @Override
    public void addRoom(String name, int floor, int size) throws RemoteException {
        buildings.get(index).addRoom(name, floor, size);
    }

    @Override
    public Room findRoom(String name) throws RemoteException {
        return buildings.get(index).findRoomByName(name);
    }

    @Override
    public Set<Room> getRooms() throws RemoteException {
        return buildings.get(index).getRooms();
    }

    @Override
    public String getName() throws RemoteException {
        return buildings.get(index).getName();
    }
}

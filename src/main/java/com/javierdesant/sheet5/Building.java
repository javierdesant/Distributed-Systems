package com.javierdesant.sheet5;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.HashSet;
import java.util.Set;

public class Building extends UnicastRemoteObject implements IBuilding {
    private final String name;
    private final Set<IRoom> rooms;

    public Building(String name, Set<IRoom> rooms) throws RemoteException {
        assert name != null : "Name must not be null";
        this.name = name;
        assert rooms != null : "Rooms must not be null";
        this.rooms = rooms;
    }

    public Building(String name) throws RemoteException {
        this(name, new HashSet<>());
    }

    public IRoom findRoom(String name) throws RemoteException {
        return rooms.stream()
                .filter(room -> {
                    try {
                        return room.getName().equals(name);
                    } catch (RemoteException e) {
                        throw new RuntimeException(e);
                    }
                })
                .findFirst()
                .orElse(null);
    }

    public void addRoom(String name, int floor, int size) throws RemoteException {
        rooms.add(new Room(name, floor, size));
    }

    public Set<IRoom> getRooms() {
        return new HashSet<>(rooms);
    }

    public String getName() {
        return name;
    }
}

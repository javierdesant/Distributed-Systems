package com.javierdesant.sheet5;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class Room extends UnicastRemoteObject implements IRoom {
    private final String name;
    private final int floor;
    private int size;

    public Room(String name, int floor, int size) throws RemoteException {
        assert name != null : "Name must not be null";
        this.name = name;
        this.floor = floor;
        assert size > 0 : "Size must be positive";
        this.size = size;
    }

    public String getName() {
        return name;
    }

    public int getFloor() {
        return floor;
    }

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        assert size > 0 : "Size must be positive";
        this.size = size;
    }
}

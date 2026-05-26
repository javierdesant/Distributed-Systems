package com.javierdesant.sheet5;

import java.io.Serializable;
import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.Set;

public interface IBuildingServer extends Remote, Serializable {
    void setBuilding(int index) throws RemoteException;

    void addRoom(String name, int floor, int size) throws RemoteException;

    Room findRoom(String name) throws RemoteException;

    Set<Room> getRooms() throws RemoteException;

    String getName() throws RemoteException;
}

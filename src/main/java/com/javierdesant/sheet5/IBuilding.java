package com.javierdesant.sheet5;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.Set;

public interface IBuilding extends Remote {
    IRoom findRoom(String s) throws RemoteException;

    void addRoom(String name, int floor, int size) throws RemoteException;

    Set<IRoom> getRooms() throws RemoteException;

    String getName() throws RemoteException;
}

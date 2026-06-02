package com.javierdesant.sheet5;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface IRoom extends Remote {

    String getName() throws RemoteException;

    int getFloor() throws RemoteException;

    int getSize() throws RemoteException;

    void setSize(int size) throws RemoteException;
}

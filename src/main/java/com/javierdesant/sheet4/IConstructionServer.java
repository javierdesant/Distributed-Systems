package com.javierdesant.sheet4;

import com.javierdesant.sheet3.Room;

import java.rmi.Remote;
import java.util.Set;

public interface IConstructionServer extends Remote {
    Room findRoomByName(String name, int id);

    void addRoom(String name, int floor, int size, int id);

    Set<Room> getRooms(int id);

    String getName(int id);
}

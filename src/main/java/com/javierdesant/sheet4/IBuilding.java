package com.javierdesant.sheet4;

import com.javierdesant.sheet3.Room;

import java.util.Set;

public interface IBuilding {
    Room findRoomByName(String name);

    void addRoom(String name, int floor, int size);

    Set<Room> getRooms();

    String getName();
}

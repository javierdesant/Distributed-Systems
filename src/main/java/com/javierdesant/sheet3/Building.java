package com.javierdesant.sheet3;

import com.javierdesant.sheet4.IBuilding;

import java.util.HashSet;
import java.util.Set;

public class Building implements IBuilding {
    private final String name;
    private final Set<Room> rooms;

    public Building(String name, Set<Room> rooms) {
        assert name != null : "Name must not be null";
        this.name = name;
        assert rooms != null : "Rooms must not be null";
        this.rooms = rooms;
    }

    public Building(String name) {
        this(name, new HashSet<>());
    }

    @Override
    public Room findRoomByName(String name) {
        return rooms.stream()
                .filter(room -> room.getName().equals(name))
                .findFirst()
                .orElse(null);
    }

    @Override
    public void addRoom(String name, int floor, int size) {
        rooms.add(new Room(name, floor, size));
    }

    @Override
    public Set<Room> getRooms() {
        return new HashSet<>(rooms);
    }

    @Override
    public String getName() {
        return name;
    }
}

package com.javierdesant.sheet5;

import java.util.HashSet;
import java.util.Set;

public class Building {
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

    public Room findRoomByName(String name) {
        return rooms.stream()
                .filter(room -> room.getName().equals(name))
                .findFirst()
                .orElse(null);
    }

    public void addRoom(String name, int floor, int size) {
        rooms.add(new Room(name, floor, size));
    }

    public Set<Room> getRooms() {
        return new HashSet<>(rooms);
    }

    public String getName() {
        return name;
    }
}

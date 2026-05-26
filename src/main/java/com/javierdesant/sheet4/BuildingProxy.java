package com.javierdesant.sheet4;

import com.javierdesant.sheet3.Room;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;
import java.util.Set;

public class BuildingProxy implements IBuilding {
    private final String server;
    private final int port;
    private final Integer index;

    public BuildingProxy(String server, int port, int index) {
        this.server = server;
        this.port = port;
        this.index = index;
    }

    public Room findRoomByName(String name) {
        assert name != null;
        System.out.println(" > Find room by name: " + name);

        Room res = null;

        try {
            byte[] bytes = new byte[name.getBytes().length + 2];
            System.arraycopy(name.getBytes(), 0, bytes, 0, name.getBytes().length);
            bytes[bytes.length - 2] = index.byteValue();
            bytes[bytes.length - 1] = 1;

            DatagramSocket aSocket = new DatagramSocket();
            InetAddress aHost = InetAddress.getByName(server);
            DatagramPacket request = new DatagramPacket(bytes, bytes.length,
                    aHost, port);
            aSocket.send(request);

            byte[] buffer = new byte[1000];
            DatagramPacket reply = new DatagramPacket(buffer, buffer.length);
            aSocket.receive(reply);

            try {
                System.out.println(" # Reply: " + new String(reply.getData()));
                ObjectInputStream is = new ObjectInputStream(new ByteArrayInputStream(reply.getData()));
                res = (Room) is.readObject();
                is.close();
            } catch (ClassNotFoundException ex) {
                System.err.println(ex);
            }
            aSocket.close();
        } catch (SocketException e) {
            System.out.println(" Socket: " + e.getMessage());
        } catch (IOException e) {
            System.out.println(" IO: " + e.getMessage());
        }

        return res;
    }

    public void addRoom(String name, String floor, String size) {
//        try {
//            this.addRoom(name, Integer.parseInt(floor), Integer.parseInt(size));
//        } catch (NumberFormatException ex) {
//            throw new IllegalArgumentException("Invalid method format for addRoom. Floor and size must be integers.");
//        }
//
//        System.out.println(" > Add room: " + name + " " + floor + " " + size);
//
//        Room res = null;
//        try {
//            byte[] bytes = new byte[name.getBytes().length + 1];
//            System.arraycopy(name.getBytes(), 0, bytes, 0, name.getBytes().length);
//            bytes[bytes.length - 1] = index.byteValue();
//
//            DatagramSocket aSocket = new DatagramSocket();
//            InetAddress aHost = InetAddress.getByName(server);
//            DatagramPacket request = new DatagramPacket(bytes, bytes.length,
//                    aHost, port);
//            aSocket.send(request);
//
//            byte[] buffer = new byte[1000];
//            DatagramPacket reply = new DatagramPacket(buffer, buffer.length);
//            aSocket.receive(reply);
//
//            try {
//                System.out.println(" # Reply: " + new String(reply.getData()));
//                ObjectInputStream is = new ObjectInputStream(new ByteArrayInputStream(reply.getData()));
//                res = (Room) is.readObject();
////                if (res == null) {
////                    System.out.println(" > Room not found");
////                } else {
////                    System.out.println(" > Room found");
////                    System.out.println(" > " + res.getName() + " " + res.getFloor() + " " + res.getSize());
////                }
//                is.close();
//            } catch (ClassNotFoundException ex) {
//                System.err.println(ex.toString());
//            }
//            aSocket.close();
//        } catch (SocketException e) {
//            System.out.println(" Socket: " + e.getMessage());
//        } catch (IOException e) {
//            System.out.println(" IO: " + e.getMessage());
//        }

    }

    public void addRoom(String name, int floor, int size) {
//        rooms.add(new Room(name, floor, size));
    }

    public Set<Room> getRooms() {
//        return new HashSet<>(rooms);
        return null;
    }

    public String getName() {
//        return name;
        return null;
    }
}
